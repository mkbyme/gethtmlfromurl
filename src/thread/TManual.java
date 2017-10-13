package thread;

import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import main.DownloadRange;
import mkgethtml.Config;
import mkgethtml.GetHtmlCss;
import mkgethtml.UrlHandler;
import mkgethtml.Enumeration.EnumConfigKey;
import models.PageConfig;

public class TManual extends TAuto implements Runnable {

	public TManual() {
		super();
	}

	public TManual(JButton btnCancel, JButton btnDownload, JButton btnResume, String txtUrl, String fileName,
			JLabel lblStatus, JTextArea txtLog, JProgressBar progressBar, PageConfig pageConfig, String ebookInfo,
			Boolean isDivideFile) {
		super(btnCancel, btnDownload, btnResume, txtUrl, fileName, lblStatus, txtLog, progressBar, ebookInfo,
				isDivideFile);
		type = 1;
		p = pageConfig;

	}

	@Override
	int getListChapter() {
		progressBar.setMaximum(100);
		progressBar.setValue(0);

		// if config encoding already is UTF-8 then do nothing, else setup it
		if (!Config.get(EnumConfigKey.ENCODING).equals("UTF-8")) {
			Config.put(EnumConfigKey.ENCODING, "UTF-8");
		}
		Document docHTML = null;
		try {
			// lablel
			// log for Range Download
			if (DownloadRange.visiable) {
				log.append("-----------------------------------------------------\r\n"
						+ "ĐÃ CHỌN TẢI TRONG PHẠM VI...ĐANG CHỜ DANH SÁCH CHƯƠNG\r\n"
						+ "-----------------------------------------------------\r\n");
			}
			lblStatus.setText("Kiểm tra chuỗi nhập vào");
			log.append("Kiểm tra...\n");
			log.setCaretPosition(log.getDocument().getLength());

			try {
				docHTML = Jsoup.parse(txtUrl);
				// update ENCONDING
				if (!docHTML.charset().name().equals(Config.get(EnumConfigKey.ENCODING))) {
					Config.put(EnumConfigKey.ENCODING, docHTML.charset().name());
				}

				encoding = Config.get(EnumConfigKey.ENCODING).toString();
			} catch (Exception e) {
				log.append("Lỗi không thể chuyển đổi sang tài liệu HTML" + "\n\tHãy chọn đúng Host."
						+ "\nCóp toàn bộ trang HTML: " + "\n\tChuột phải -> ViewPageSource(Xem Nguồn Trang)"
						+ "\n\tCTRL + A -> CTRL + C, rồi dán vào InputHTML");
				log.setCaretPosition(log.getDocument().getLength());
			}

			// using for pattern get.
			ArrayList<String> arr = new ArrayList<>();
			String cssQueryGetListChapter = p.getCssQueryGetListChapter().replaceAll("\\$([\\w\\d\\\\W\\D=\\&\\;])*",
					"");
			if (p.getCssQueryGetListChapter().contains("{")) {
				arr = GetHtmlCss.getSpecialStringFromQuery(p.getCssQueryGetListChapter());
				cssQueryGetListChapter = cssQueryGetListChapter.substring(0, cssQueryGetListChapter.indexOf("{"));
			}

			Element listTagAUrl = null;
			// if has pattern
			if (p.getCssQueryGetListChapter().contains("{")) {
				listTagAUrl = GetHtmlCss.getListTagAUrlSpecialCssQuery(docHTML, cssQueryGetListChapter, arr);
			} else {
				listTagAUrl = docHTML.select(p.getCssQueryGetListChapter()).first();
			}

			// perform change url
			if (!p.getIsChapterLinkAsolute()) {
				listTagAUrl.select("a").iterator().forEachRemaining((link) -> {
					link.attr("href", UrlHandler.normalizeHostAndPath(p.getPageCode(), link.attr("href")));
				});
			}

			storyTitle = docHTML.title();

			int size = listTagAUrl.select("a").size();

			if (size < 1) {
				log.append("Không tìm thấy đường dẫn chương" + "\n\tHãy chọn đúng Host." + "\nCóp toàn bộ trang HTML: "
						+ "\n\tChuột phải -> ViewPageSource(Xem Nguồn Trang)"
						+ "\n\tCTRL + A -> CTRL + C, rồi dán vào InputHTML" + "\n* Hãy chắc chắn là đã config đúng");
				log.setCaretPosition(log.getDocument().getLength());
				return -1;
			}

			lblStatus.setText("Scanned page index: " + size + "/" + size + " complete");
			log.append(lblStatus.getText() + "\n");
			log.setCaretPosition(log.getDocument().getLength());

			lblStatus.setText("Scanning chapter url...\n");
			log.append("Đang quét đường dẫn chapter...\n");
			log.setCaretPosition(log.getDocument().getLength());

			String tempURL = "";
			for (int i = 0; i < size; i++) {
				// check real link.
				tempURL = listTagAUrl.select("a").eq(i).attr("href").toString();
				if (!tempURL.startsWith("http")) {
					tempURL = UrlHandler.normalizeHost(p.getPageCode()) + UrlHandler.normalizePath(tempURL);
				}
				if (tempURL.trim().length() > 20) {
					listChapter.add(tempURL);
					log.append("Tìm thấy: " + listChapter.get(i) + "\n");
					log.setCaretPosition(log.getDocument().getLength());
				}

			}
			// size
			size = listChapter.size();
			inteval = size / 100;
			if (inteval == 0) {
				inteval = 1;
			}
		} catch (Exception e) {
			log.append("Lỗi: " + e.getMessage());
			return -1;
		}
		return 0;
	}

}
