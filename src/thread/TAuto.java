package thread;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import main.DownloadRange;
import mkgethtml.Config;
import mkgethtml.Enumeration.EnumConfigKey;
import mkgethtml.GetHtmlCsMix;
import mkgethtml.GetHtmlCss;
import mkgethtml.UrlHandler;
import models.PageConfig;
import utils.CommonExceptionHandle;
import utils.CommonValue;

/**
 * @author Adminz
 *
 */
/**
 * @author Adminz
 *
 */
public class TAuto implements Runnable {

	Thread t;
	String fileName;
	String tempFileName;
	String txtUrl;
	String ebookInfo;
	JButton btnCancel, btnDownload, btnResume;
	String storyTitle = "";
	JLabel lblStatus;
	JTextArea log;
	JProgressBar progressBar;
	int count = 0;
	int inteval = 0;
	int size = 0;
	int type = 0;
	Boolean isFinish = false;
	public ArrayList<String> listChapter;
	public PageConfig p;
	public String storyTempFolder = "";
	final Object lockO = new Object();
	public static String lineBreak = System.getProperty("line.separator");
	String encoding = "UTF-8";

	ArrayList<MutilDownload> mutilThread;

	public TAuto() {
	}

	public TAuto(JButton btnCancel, JButton btnDownload, JButton btnResume, String txtUrl, String fileName,
			JLabel lblStatus, JTextArea txtLog, JProgressBar progressBar, String ebookInfo) {

		this.txtUrl = txtUrl;
		this.ebookInfo = ebookInfo;
		this.fileName = fileName;
		this.lblStatus = lblStatus;
		this.log = txtLog;
		this.progressBar = progressBar;
		this.btnCancel = btnCancel;
		this.btnDownload = btnDownload;
		this.btnResume = btnResume;
		try {
			tempFileName = Paths.get(fileName).toFile().getName();
			if (!tempFileName.contains(".html"))
				tempFileName += ".html";
		} catch (Exception e1) {
			txtLog.append("Error: TÊN FILE CÓ CHỨA KÝ TỰ ĐẶC BIỆT\r\n" + e1.getMessage() + "\r\n");
		}

		btnCancel.setEnabled(true);
		btnDownload.setEnabled(false);

		count = 0;
		storyTitle = "";

		listChapter = new ArrayList<>();
		mutilThread = new ArrayList<>();
		if (txtUrl.length() < 1000) {
			URL u;
			try {
				u = new URL(txtUrl);

				if (Config.isSupport(u.getHost()) == 1)
					this.p = Config.getByPageCode(u.getHost());
			} catch (IOException e) {
				log.append("Error: " + e.getMessage());
				log.setCaretPosition(log.getDocument().getLength());
				e.printStackTrace();
			}
		}
	}

	@Override
	public void run() {
		btnCancel.setEnabled(true);
		btnDownload.setEnabled(false);
		btnResume.setEnabled(false);
		doWork();
	}

	public void start() {
		t = new Thread(this, "Dowork");
		t.start();
	}

	public void cancel() {
		if (t != null) {
			for (MutilDownload md : mutilThread) {
				md.cancel();
			}
			t.checkAccess();
			t.interrupt();
			t = null;
			lblStatus.setText("Ngừng");

			btnCancel.setEnabled(false);
			btnDownload.setEnabled(true);
		}
	}

	void doWork() {
		if (count == 0) {
			log.setText("");
			getListChapter();
			size = listChapter.size();
			inteval = size / 100;
			if (inteval == 0)
				inteval = 1;
			// Show Frame to set Range.
			if (main.DownloadRange.visiable) {

				DownloadRange dr = new DownloadRange();
				dr.spinnerStart.setModel(
						new SpinnerNumberModel(new Integer(1), new Integer(1), new Integer(size - 1), new Integer(1)));
				dr.spinnerEnd.setModel(
						new SpinnerNumberModel(new Integer(size), new Integer(1), new Integer(size), new Integer(1)));
				dr.setVisible(true);

				lblStatus.setText("Total: " + size + " Chapters");
				while (!main.DownloadRange.setComplete)
					try {
						Thread.sleep(100);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				// reset to none
				main.DownloadRange.setComplete = false;
				main.DownloadRange.visiable = false;

				// check range
				if (DownloadRange.start < 0) {
					DownloadRange.start = 1;
					DownloadRange.end = size;
				}
				// list start from 0 -> so...
				List<String> sub = listChapter.subList(--DownloadRange.start, DownloadRange.end);
				listChapter = new ArrayList<>(sub);
				size = listChapter.size();
				DownloadRange.start = DownloadRange.end = 0;
			}
			generateNewMutilThread();

		} else {
			generateMutilThreadFromLogFile();
		}

		// start thread.
		for (MutilDownload thread : mutilThread) {
			thread.start();
		}
	}

	int getListChapter() {

		progressBar.setMaximum(100);
		progressBar.setValue(0);

		Document docHTML = null;
		Element listTagAUrl = null;
		int totalPageCount = 0;
		// if config encoding already is UTF-8 then do nothing, else setup it
		if (!Config.get(EnumConfigKey.ENCODING).equals("UTF-8"))
			Config.put(EnumConfigKey.ENCODING, "UTF-8");

		try {
			lblStatus.setText("Kiểm tra kết nối...");
			// log for Range Download
			if (DownloadRange.visiable)
				log.append("-----------------------------------------------------\r\n"
						+ "ĐÃ CHỌN TẢI TRONG PHẠM VI...ĐANG CHỜ DANH SÁCH CHƯƠNG\r\n"
						+ "-----------------------------------------------------\r\n");
			log.append("Khởi chạy\n");
			log.setCaretPosition(log.getDocument().getLength());

			// truyencv.com
			if (p.getPageCode().equalsIgnoreCase("truyencv.com")) {
				listChapter.addAll(GetHtmlCsMix.getListChaptersOnPageTruyenCV(txtUrl, p.getCssQueryGetListChapter()));
				return 0;
			}

			ArrayList<String> arr = new ArrayList<>();
			String cssQueryGetListChapter = p.getCssQueryGetListChapter().replaceAll("\\;([\\w\\d\\\\W\\D=\\&\\;])*",
					"");
			if (p.getCssQueryGetListChapter().contains("{")) {
				arr = GetHtmlCss.getSpecialStringFromQuery(p.getCssQueryGetListChapter());
				cssQueryGetListChapter = cssQueryGetListChapter.substring(0, cssQueryGetListChapter.indexOf("{"));
			}

			String hostPattern = UrlHandler.getHostFromPattern(p.getCssQueryGetListChapter(), txtUrl);
			String pageingPattern = "";
			Boolean isAsoluted = p.getIsChapterLinkAsolute();
			URL u = new URL(txtUrl);

			// get Charset AutoMatic
			docHTML = Jsoup.connect(txtUrl)
					.userAgent(
							"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
					.timeout(30 * 1000).get();
			// update ENCONDING
			if (!docHTML.charset().name().equals(Config.get(EnumConfigKey.ENCODING))) {
				Config.put(EnumConfigKey.ENCODING, docHTML.charset().name());
			}

			encoding = Config.get(EnumConfigKey.ENCODING).toString();

			// get listChapter on site;
			for (int i = 0; i < 10000; i++) {
				// processBar
				if (i % 100 == 0) {
					lblStatus.setText("Leech page index:" + (i + 1) + " /?");
					progressBar.setValue(progressBar.getValue() + 1);
				}
				String urlTemp = txtUrl + pageingPattern + (i + 1);

				if (i == 0) {
					urlTemp = txtUrl;
					//txtUrl = UrlHandler.normalizeHost(txtUrl);
				} else if (p.getPagingPattern().contains("{")) {

					if (pageingPattern.contains("-")) {
						urlTemp = UrlHandler.getPagePatternUrl(p.getPagingPattern(), txtUrl,
								pageingPattern.replaceFirst("\\{[\\w\\W]*\\}", String.valueOf(i)));
					} else
						urlTemp = UrlHandler.getPagePatternUrl(p.getPagingPattern(), txtUrl,
								pageingPattern.replaceFirst("\\{\\w*\\}", String.valueOf(i + 1)));
				}
				// get doc by ENCODING
				docHTML = Jsoup.parse(mkgethtml.GetHtmlCss.getHtmlStringFromURLbyCharset(urlTemp), encoding);

				// first only
				if (i == 0) {
					storyTitle = docHTML.title();
					if (p.getPagingPattern().contains(";"))
						pageingPattern = p.getPagingPattern().substring(0, p.getPagingPattern().indexOf(";"));
					else
						pageingPattern = p.getPagingPattern();

					if (p.getIsForumType()) {
						GetHtmlCsMix.getTotalPageOfForum(docHTML, urlTemp, p.getCssQueryGetListChapter(),
								p.getPagingPattern(), lblStatus, log).select("a").forEach(link -> {
									listChapter.add(link.attr("href"));
								});
						break;
					}
				}

				// Check cssGetListChapter is Normal or special
				if (p.getCssQueryGetListChapter().contains("{")) {
					listTagAUrl = GetHtmlCss.getListTagAUrlSpecialCssQuery(docHTML, cssQueryGetListChapter, arr);
				} else
					listTagAUrl = docHTML.select(cssQueryGetListChapter).first();
				// re-link
				if (!isAsoluted) {
					String cssListChapterTemp = p.getCssQueryGetListChapter();
					listTagAUrl.select("a").iterator().forEachRemaining((link) -> {
						String newLink = "";
						if (cssListChapterTemp.contains(";")) {
							newLink = UrlHandler.normalizeHostAndPath(hostPattern, link.attr("href"));
						} else {
							newLink = UrlHandler.normalizeHostAndPath(u.getHost(), link.attr("href"));
						}
						link.attr("href", newLink);
						// System.out.println(newLink);
					});
				} else {
					listTagAUrl.select("a").iterator().forEachRemaining((link) -> {
						link.attr("href", UrlHandler.normalizeHost(link.attr("href")));
					});
				}

				// break if not found.
				if (i > 0) {
					if (listTagAUrl == null || GetHtmlCss.checkPageFound(listTagAUrl, listChapter.get(0),
							listChapter.get(listChapter.size() - 1), p))
						break;
				}

				listChapter.addAll(GetHtmlCss.getListChaptersOnPage(listTagAUrl));

				totalPageCount++;

				// logs
				log.append("Leeched page: " + urlTemp + "\n");
				log.setCaretPosition(log.getDocument().getLength());

				docHTML.childNodes().stream().close();

				lblStatus.setText("Leech page index: " + totalPageCount + "/" + totalPageCount + " complete");
				log.append(lblStatus.getText() + "\n");
				log.setCaretPosition(log.getDocument().getLength());

			}
			progressBar.setValue(0);
			// size
			size = listChapter.size();

			// Revert List
			if (p.getIsRevertChapterList()) {
				int i = size - 1;
				int j = 0;
				while (i >= j) {
					String temp = listChapter.get(i);
					listChapter.set(i, listChapter.get(j));
					listChapter.set(j, temp);
					i--;
					j++;
				}

			}
		} catch (Exception e) {
			log.append("Error: " + e.getMessage() + "\r\n");
			log.setCaretPosition(log.getDocument().getLength());
			return -1;
		}
		return 0;

	}

	/**
	 * update Form UI from thread
	 * 
	 * @param chapterIndex
	 * @param chapterTitle
	 */
	public void updateUICount(String chapterTitle, int threadID, int index) {
		synchronized (lockO) {
			lblStatus.setText("Đang tải[" + (count + 1) + "/" + size + "]: "
					+ (chapterTitle.length() < 50 ? chapterTitle : chapterTitle.substring(0, 50) + "..."));
			if (count % inteval == 0)
				progressBar.setValue((int) ((float) count / size * 100));
			count++;
		}
	}

	/**
	 * Check that work are done or not., synchronized method
	 */
	public void checkFinish() {
		synchronized (lockO) {
			if (!isFinish && count >= size) {
				isFinish = true;
				try {
					// Has error occur when saving
					Boolean isError = false;
					Thread.sleep(500);
					log.append("Hoàn tất\nBắt đầu ghi file...\n");
					log.setCaretPosition(log.getDocument().getLength());

					progressBar.setValue(100);
					// ghi file
					BufferedWriter writter;

					writter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), encoding));

					// if not html -> allow write table of content.
					if (!fileName.contains(".txt")) {
						writter.write(CommonValue.getHtmlOpenString(storyTitle));
						if (ebookInfo != null && !ebookInfo.isEmpty()) {
							writter.write(CommonValue.getAnchorIDandTitle(-1, "Thông Tin Ebook"));
						}
					}
					// concate file.
					Path dir = Paths.get(storyTempFolder);
					Boolean firstTime = true;
					BufferedReader br = null;
					try {
						DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.{html}");

						for (Path entry : stream) {

							if (firstTime) {
								if (entry.toFile().getName().startsWith("C") && !fileName.contains(".txt")) {
									writter.write("<a name=\"start\"></a>");
									if (ebookInfo != null && !ebookInfo.isEmpty())
										writter.write(ebookInfo);
									firstTime = false;
								}
							}
							br = new BufferedReader(
									new InputStreamReader(new FileInputStream(entry.toFile()), encoding));
							String line = "";
							if (!fileName.contains(".txt"))
								while ((line = br.readLine()) != null) {
									writter.write(line + lineBreak);
								}
							else
								while ((line = br.readLine()) != null) {
									// line break
									line = line.replaceAll("<\\/?(?:h|br|p)[^>]*>", lineBreak);
									// remove tag
									line = line.replaceAll("<[^>]*>", "");
									line = line.replace("&nbsp;", "");

									writter.write(line);
								}
							br.close();
						}
					} catch (IOException x) {
						CommonExceptionHandle.HandleException(x, "Xảy ra ghi lưu tệp tin");
						System.err.println(x);
						x.printStackTrace();
						isError = true;
					} finally {
						if (br != null)
							br.close();
					}
					if (!fileName.contains(".txt"))
						writter.write(CommonValue.getHtmlCloseString());
					writter.close();

					lblStatus.setText("Ngừng");
					// reenable button
					btnCancel.setEnabled(false);
					btnDownload.setEnabled(true);
					if (!isError)

					{
						log.append("Đã ghi ra tệp");
						log.setCaretPosition(log.getDocument().getLength());

						JOptionPane.showMessageDialog(null, "Đã tải xong!");
						// clean temp files
						deleteOldFiles();
					} else {
						log.append("Ghi tệp bị lỗi");
						log.setCaretPosition(log.getDocument().getLength());
					}

				} catch (IOException | InterruptedException e) {
					log.append("Error: " + e.getMessage() + "\r\n");
					log.setCaretPosition(log.getDocument().getLength());
					e.printStackTrace();
					btnResume.setEnabled(true);
					CommonExceptionHandle.HandleException(e, "Xảy ra khi bắt đầu ngừng thread và chuẩn bị lưu");

				}
			}
		}
	}

	void generateNewMutilThread() {
		try {
			// Create temp folder
			Path ptemp = Paths.get(System.getProperty("java.io.tmpdir"), tempFileName);
			if (Files.exists(ptemp)) {
				deleteOldFiles();
			}
			Files.createDirectory(ptemp);

			storyTempFolder = ptemp.toString();
			size = listChapter.size();
			// gen thread
			int numThread = CommonValue.getNumThread();
			int chunk = size / numThread;
			Path pHead, pContent, pIndex;

			for (int i = 0; i < (numThread - 1); i++) {
				mutilThread.add(new MutilDownload(i * chunk, (i * chunk) + chunk, i, tempFileName, type, this));
				// Create Temp File for each thread.
				pHead = Paths.get(storyTempFolder, "AH" + i + tempFileName);
				pContent = Paths.get(storyTempFolder, "C" + i + tempFileName);
				pIndex = Paths.get(storyTempFolder, "INDEX" + i + ".txt");
				if (!pHead.toFile().exists())
					Files.createFile(pHead);
				if (!pContent.toFile().exists())
					Files.createFile(pContent);
				if (!pIndex.toFile().exists())
					Files.createFile(pIndex);
			}
			// LastThread
			mutilThread
					.add(new MutilDownload((numThread - 1) * chunk, size, (numThread - 1), tempFileName, type, this));
			pHead = Paths.get(storyTempFolder, "AH" + (numThread - 1) + tempFileName);
			pContent = Paths.get(storyTempFolder, "C" + (numThread - 1) + tempFileName);
			pIndex = Paths.get(storyTempFolder, "INDEX" + (numThread - 1) + ".txt");
			if (!pHead.toFile().exists())
				Files.createFile(pHead);
			if (!pContent.toFile().exists())
				Files.createFile(pContent);
			if (!pIndex.toFile().exists())
				Files.createFile(pIndex);

		} catch (IOException e1) {
			e1.printStackTrace();
			log.append("Error: " + e1.getMessage() + "\r\n");
			log.setCaretPosition(log.getDocument().getLength());
			CommonExceptionHandle.HandleException(e1, "Lỗi khởi tạo tiến trình tải truyện, hãy thử chọn tên khác");
		}
	}

	void generateMutilThreadFromLogFile() {
		mutilThread.clear();
		log.append("\n------------------------------------" + "\nCONTINUE FROM INDEX: " + count + "/" + size
				+ "\n------------------------------------\n");
		log.setCaretPosition(log.getDocument().getLength());

		// resume, load index of thread from file

		// read last indexs
		Path dir = Paths.get(storyTempFolder);
		ArrayList<Integer> arr = new ArrayList<>();

		try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.{txt}")) {
			for (Path entry : stream) {
				arr.add(Integer.parseInt(Files.readAllLines(entry).get(0)));
			}
		} catch (IOException x) {
			System.err.println(x);
		}
		int chunk = size / CommonValue.getNumThread();
		count = 0;
		for (int i = 0; i < arr.size() - 1; i++) {
			count += (arr.get(i) - i * chunk) + 1;
			mutilThread.add(new MutilDownload(arr.get(i) + 1, (i * chunk) + chunk, i, tempFileName, type, this));
		}
		// last thread.
		int lastIndex = arr.size() - 1;
		count += (arr.get(lastIndex) - lastIndex * chunk) + 1;
		mutilThread.add(new MutilDownload(arr.get(lastIndex) + 1, size, lastIndex, tempFileName, type, this));

	}

	void deleteOldFiles() {
		Path ptemp = Paths.get(System.getProperty("java.io.tmpdir"), tempFileName);
		if (Files.exists(ptemp)) {
			try (DirectoryStream<Path> stream = Files.newDirectoryStream(ptemp, "*")) {
				for (Path entry : stream) {
					Files.delete(entry);
				}
			} catch (IOException x) {
				System.err.println(x);
			}
			try {
				Files.delete(ptemp);
			} catch (IOException e) {
				e.printStackTrace();
				log.append("Error: " + e.getMessage() + "\r\n");
				log.setCaretPosition(log.getDocument().getLength());

			}
		}
	}

	void saveDownloadFile() {

	}
}
