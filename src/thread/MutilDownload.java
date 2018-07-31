package thread;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.nio.file.Paths;

import mkgethtml.GetHtmlCsMix;
import mkgethtml.GetHtmlCss;
import models.Chapter;
import utils.CommonValue;

/**
 * @author Adminz
 *
 */
public class MutilDownload implements Runnable {

	int start;
	int end;
	int type;
	int threadID;
	String fileName;
	String cssChapterTitle = "";
	String cssChapterContent = "";
	String cssRemoveContent = "";
	Boolean isChapterLinkAsolute = true;
	Boolean isEnableChapterSign = false;
	Boolean isForumType = false;
	Boolean isUseHttpURLConnection = true;
	Thread t = null;
	Path pHead, pContent, pIndex, pSingle, pIndexBak;
	OutputStreamWriter oswHead = null, oswContent = null, oswSingle = null;
	RandomAccessFile ranIndex = null, ranIndexBak = null;
	TAuto tAuto;
	/**
	 * object hold thread
	 */
	final Object lockO = new Object();

	public MutilDownload(int start, int end, int id, String fileName, int type, TAuto tAuto) {
		this.start = start;
		this.end = end;
		this.fileName = fileName;
		this.type = type;// 1 auto ; 0 - manual
		this.threadID = id;
		this.tAuto = tAuto;
		t = new Thread(this);

		pHead = Paths.get(tAuto.storyTempFolder, "AH" + threadID + fileName);
		pContent = Paths.get(tAuto.storyTempFolder, "C" + threadID + fileName);
		pIndex = Paths.get(tAuto.storyTempFolder, "INDEX" + threadID + ".txt");
		pIndexBak = Paths.get(tAuto.storyTempFolder, "INDEX" + threadID + ".bak.txt");
		try {
			// not divide file
			if (!tAuto.isDivideFile) {
				oswHead = new OutputStreamWriter(new FileOutputStream(pHead.toString(), true),
						Charset.forName(tAuto.encoding));
				oswContent = new OutputStreamWriter(new FileOutputStream(pContent.toString(), true),
						Charset.forName(tAuto.encoding));

				ranIndex = new RandomAccessFile(pIndex.toFile(), "rw");
				ranIndexBak = new RandomAccessFile(pIndexBak.toFile(), "rw");
			} else {
				// folder path divide single file
				pSingle = Paths.get(tAuto.folderMutilFilePath);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	/**
	 * pause or stop thread.
	 */
	public void cancel() {
		if (t != null) {
			t.checkAccess();
			t.interrupt();
			t = null;
			try {
				if (ranIndex != null) {
					ranIndex.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (ranIndexBak != null) {
					ranIndexBak.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswHead != null) {
					oswHead.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswContent != null) {
					oswContent.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswSingle != null) {
					oswSingle.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}

		}
	}

	@Override
	public void run() {
		cssChapterTitle = tAuto.p.getCssQueryGetChapterTitle();
		cssChapterContent = tAuto.p.getCssQueryGetChapterContent();
		cssRemoveContent = tAuto.p.getCssFilter();
		isChapterLinkAsolute = tAuto.p.getIsChapterLinkAsolute();
		isEnableChapterSign = tAuto.p.getIsEnableChapterSign();
		isForumType = tAuto.p.getIsForumType();
		isUseHttpURLConnection = tAuto.p.getIsUseJsoupGet();
		String sPageCode = tAuto.p.getPageCode().toLowerCase();

		try {
			for (int i = start; i < end; i++) {
				Chapter c = new Chapter();
				// forum type
				if (isForumType) {
					c = GetHtmlCsMix.getChapterTitleAndContentOfForum(i, tAuto.listChapter.get(i), cssChapterTitle,
							cssChapterContent, cssRemoveContent, isEnableChapterSign);
				}
				// sstruyen.com (specs host)
				else if (sPageCode.equals("sstruyen.com")) {
					c = GetHtmlCsMix.getChapterTitleAndContentSSTruyen(i, tAuto.listChapter.get(i), cssChapterTitle,
							cssChapterContent, isEnableChapterSign);
					// default (all)
				}
				// tangthucac.com (specs host)
				else if (sPageCode.equals("tangthucac.com")) {
					c = GetHtmlCsMix.getChapterTitleTangThuCacDotCom(tAuto.txtUrl, i + 1, tAuto.listChapter.get(i),
							cssChapterTitle, cssChapterContent, cssRemoveContent, isEnableChapterSign);
				} else if (sPageCode.equals("truyencv.com")) {
					c = GetHtmlCss.getChapterTitleAndContent(i, tAuto.listChapter.get(i), cssChapterTitle,
							cssChapterContent, cssRemoveContent, isEnableChapterSign, isUseHttpURLConnection);
					// if need to do input capcha
					if (c.getIsHasCapchaBlock()) {
						// if before that is done and got RECAPTCHA then set
						// flags to false and call
						if (tAuto.isDoneCapcha) {
							tAuto.isDoneCapcha = false;
							tAuto.isShowDoCapchaDiaglog = false;
						}
						Chapter check = tAuto.checkGoogleRecapcha(c, i, cssChapterTitle, cssChapterContent,
								cssRemoveContent, isEnableChapterSign);
						Thread.sleep(200);
						if (check != null) {
							c = check;
						}
					}

				} else {
					c = GetHtmlCss.getChapterTitleAndContent(i, tAuto.listChapter.get(i), cssChapterTitle,
							cssChapterContent, cssRemoveContent, isEnableChapterSign, isUseHttpURLConnection);
				}

				if (!tAuto.isDivideFile) {
					if (!c.getTitle().isEmpty()) {
						if (isForumType) {
							oswHead.write(c.getTitle());
						} else {
							oswHead.write(CommonValue.getAnchorIDandTitle(i, c.getTitle()));
						}
					}
					oswContent.write(c.getContent());
					if (i > -1) {
						String value = String.valueOf(i);
						ranIndex.setLength(0);
						ranIndex.writeBytes(value);
						ranIndexBak.setLength(0);
						ranIndexBak.writeBytes(value);
					}
				} else {
					// write single file
					Path saveSingle = Paths.get(tAuto.folderMutilFilePath,
							tAuto.fileNameWithoutExtension + "-" + String.valueOf(i + 1) + tAuto.extension);
					if (tAuto.extension == ".txt") {
						c.setTitle(tAuto.removeHtmlString(c.getTitle()));
						c.setContent(tAuto.removeHtmlString(c.getContent()));
					}
					if (!c.getContent().contains(c.getTitle())) {
						if (tAuto.extension == ".txt") {
							c.setContent(c.getTitle() + TAuto.lineBreak + c.getContent());
						} else {
							c.setContent(c.getTitle() + "<br/>" + c.getContent());
						}
					}
					oswSingle = new OutputStreamWriter(new FileOutputStream(saveSingle.toFile()),
							Charset.forName(tAuto.encoding));

					// text
					if (tAuto.extension == ".txt") {
						oswSingle.write(c.getContent());
					} else {
						// html
						oswSingle.write(CommonValue.getHtmlOpenString(c.getTitle() + " - " + tAuto.storyTitle));
						oswSingle.write(c.getContent());
						oswSingle.write(CommonValue.getHtmlCloseString());
					}
					oswSingle.close();
				}
				tAuto.updateUICount(c.getTitle(), threadID, i);
				Thread.sleep(CommonValue.SLEEP_TIME);

			}
		} catch (IOException | InterruptedException e) {
			try {
				if (ranIndex != null) {
					ranIndex.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (ranIndexBak != null) {
					ranIndexBak.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswHead != null) {
					oswHead.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswContent != null) {
					oswContent.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswSingle != null) {
					oswSingle.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
			tAuto.log.append(e.getMessage());
			tAuto.log.setCaretPosition(tAuto.log.getDocument().getLength());
		} finally {
			try {
				if (ranIndex != null) {
					ranIndex.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (ranIndexBak != null) {
					ranIndexBak.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswHead != null) {
					oswHead.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswContent != null) {
					oswContent.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			try {
				if (oswSingle != null) {
					oswSingle.close();
				}
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			tAuto.checkFinish();
		}
	}

	/**
	 * Start thread
	 */
	public void start() {
		t = new Thread(this);
		t.start();
	}

}
