package mkgethtml;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JLabel;
import javax.swing.JTextArea;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import models.Chapter;
import utils.CommandValue;

public class GetHtmlCsMix {

	private static String userAgent = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36";

	/**
	 * Use for host truyencv.com only
	 * 
	 * @param url
	 * @param cssQuery
	 *            - get button ShowChapter
	 * @return
	 * @throws IOException
	 */
	public static ArrayList<String> getListChaptersOnPageTruyenCV(String url, String cssQuery) throws IOException {
		Document htmlPage = null;

		ArrayList<String> listChapter = new ArrayList<>();
		try {
			htmlPage = Jsoup.connect(url).userAgent(userAgent).timeout(CommandValue.TIME_OUT * 1000).get();
		} catch (Exception e) {
			return listChapter;
		}
		String type = url.replaceAll("(http:\\/\\/truyencv.com)", "");
		type = type.replaceAll("[\\-\\/]", " ").trim();

		String media_id = htmlPage.select(cssQuery).first().attr("onclick");
		media_id = media_id.split("'")[1];

		String ajaxUrl = "http://truyencv.com/index.php";
		String urlParameters = "showChapter=1&media_id=" + media_id + "&number=9999&page=1&type=" + type;

		htmlPage = Jsoup.parse(getContentFromAjaxRequest(ajaxUrl, urlParameters, null));

		htmlPage.select("a").forEach((a) -> {
			listChapter.add(a.attr("href").toString());
		});
		return listChapter;
	}

	/**
	 * Use for Sstruyen.com
	 * 
	 * @param id
	 *            - number of chapter
	 * @param chapterUrl
	 * @param cssSelecTitle
	 * @param cssSelectContent
	 * @param isEnableChapterSignal
	 * @return {@link Chapter}
	 */
	public static Chapter getChapterTitleAndContentSSTruyen(int id, String chapterUrl, String cssSelecTitle,
			String cssSelectContent, Boolean isEnableChapterSignal) {
		Chapter back = new Chapter();

		Document htmlPage = null;

		try {
			htmlPage = Jsoup.connect(chapterUrl).userAgent(userAgent).timeout(CommandValue.TIME_OUT * 1000).get();
		} catch (Exception e) {
			return back;
		}

		Elements content = htmlPage.select(cssSelectContent);

		if (content == null)
			return back;
		String contentStr = content.html().replaceAll("\\;?var", "#");
		// Get chapterID & Time
		String[] arr = contentStr.split("#");
		String chapterID = arr[1].split("=")[1].trim();
		String time = arr[2].split("=")[1].trim();
		time = time.replaceAll("[\\-\\:\\s\\\"]", "");
		String urlParam = "http://sstruyen.com/doc-truyen/index.php?ajax=ct&id=" + chapterID + "&t=" + time;
		try {
			content = Jsoup.connect(urlParam).userAgent(userAgent).get().getAllElements();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// get list img
		Elements imgs = content.select("img");

		htmlPage.children().stream().close();

		StringBuilder sb = new StringBuilder();
		int startPos = 0, lastPos = -1;

		sb.append(content.toString());

		for (int i = 0; i < imgs.size(); i++) {
			lastPos = sb.indexOf("<img", startPos);
			String strInsert = "<a target=\"_self\" class=\"chapter-img\" href=\"" + imgs.get(i).attr("src").toString()
					+ "\">" + "Xem ảnh " + (i + 1) + " của chương.</a><br/>";
			if (lastPos > -1) {
				sb.insert(lastPos, strInsert);
			}

			startPos = lastPos + strInsert.length() + 10;
		}

		if (isEnableChapterSignal) {
			if (htmlPage.select(cssSelecTitle).size() == 0)
				back.setTitle(CommandValue.getChapterNameWithSignal(id + 1, ""));
			else
				back.setTitle(CommandValue.getChapterNameWithSignal(id + 1,
						htmlPage.select(cssSelecTitle).first().text().trim()));
		} else if (!htmlPage.select(cssSelecTitle).isEmpty())
			back.setTitle(htmlPage.select(cssSelecTitle).first().text().trim());
		else
			back.setTitle("");

		back.setContent(CommandValue.getIDandTitleString(id, back.getTitle()) + sb.toString());

		if (imgs.size() > 0) {
			back.setContent(CommandValue.getIDandTitleString(id, back.getTitle())
					+ "<p style=\"font-size:8pt\"><i>*Chương có nội dung hình ảnh</t></p>" + sb.toString());
		}

		return back;

	}

	public static String getContentFromAjaxRequest(String url, String urlParameters,
			HashMap<String, String> requestHeaders) throws IOException {

		byte[] postData = urlParameters.getBytes(StandardCharsets.UTF_8);

		URL u = new URL(url);
		HttpURLConnection conn = (HttpURLConnection) u.openConnection();
		conn.setDoOutput(true);
		conn.setInstanceFollowRedirects(false);
		conn.setRequestMethod("POST");
		conn.setRequestProperty("User-Agent", userAgent);

		if (requestHeaders != null) {
			for (String key : requestHeaders.keySet()) {
				conn.setRequestProperty(key, requestHeaders.get(key));
			}
		}

		conn.setUseCaches(false);

		try (DataOutputStream wr = new DataOutputStream(conn.getOutputStream())) {
			wr.write(postData);
		}

		conn.connect();

		BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
		String tempReader = "";
		StringBuilder sb = new StringBuilder();
		// get respond content.
		while ((tempReader = br.readLine()) != null) {
			sb.append(tempReader);
			sb.append("\r\n");
		}

		br.close();
		conn.disconnect();

		return sb.toString();

	}

	/**
	 * Use for get content on Forum site
	 * 
	 * @param isEnableChapterSign
	 * @param cssRemoveContent
	 * @param cssChapterContent
	 * @param cssChapterTitle
	 * 
	 * @return {@link Chapter}
	 */
	public static Chapter getChapterTitleAndContentOfForum(int id, String chapterUrl, String cssChapterTitle,
			String cssChapterContent, String cssRemoveContent, Boolean isEnableChapterSign) {
		Chapter back = new Chapter();

		Document htmlPage = null;

		try {
			htmlPage = Jsoup.connect(chapterUrl)
					.userAgent(
							"Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_1) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/45.0.2454.101 Safari/537.36")
					.timeout(CommandValue.TIME_OUT * 1000).get();
		} catch (Exception e) {
			return back;
		}

		Elements content = htmlPage.select(cssChapterContent);

		if (content == null)
			return back;

		StringBuilder sb = new StringBuilder();

		// get list img
		Elements imgs = content.select("img");

		htmlPage.children().stream().close();

		int startPos = 0, lastPos = -1;

		if (imgs.size() > 0) {
			sb.append(content.html());
			for (int i = 0; i < imgs.size(); i++) {
				lastPos = sb.indexOf("<img", startPos);
				String strInsert = "<a target=\"_self\" class=\"chapter-img\" href=\""
						+ imgs.get(i).attr("src").toString() + "\">" + "Xem ảnh " + (i + 1)
						+ " của chương.</a><br/>";
				if (lastPos > -1) {
					sb.insert(lastPos, strInsert);
				}
				startPos = lastPos + strInsert.length() + 10;
			}
			// cast content modifired to Node
			content.html(sb.toString());
		}

		// remove unwanted content
		String[] listFilter;
		try {
			listFilter = cssRemoveContent.split(";");
			for (String str : listFilter) {
				if (!str.isEmpty()) {
					if (GetHtmlCss.isHtmlAttr(str)) {
						String attrName = str.substring(str.indexOf("[") + 1, str.length() - 1);
						content.select(str).removeAttr(attrName);
					} else
						content.select(str).remove();
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		sb = new StringBuilder();
		sb.append(CommandValue.getIDandTitleString(id + 1, ""));

		StringBuilder sbTitle = new StringBuilder();
		sbTitle.append(CommandValue.getAnchorIDandTitle(id + 1, "Page " + (id + 1)));

		if (imgs.size() > 0) {
			sb.append("<p style=\"font-size:8pt\"><i>*Chương có nội dung hình ảnh</t></p>");
		}
		int spaceID = id * 250 + 5;// space for auto index
		int i = 0;
		for (Iterator<Element> iterator = content.iterator(); iterator.hasNext();) {
			Element element = iterator.next();
			String title = CommandValue.getAnchorIDandTitle(spaceID, "Page " + (id + 1) + "-#" + ++i);
			sbTitle.append(title);
			sb.append(CommandValue.getIDandTitleString(spaceID, "Page " + (id + 1) + "-#" + i));
			sb.append(element.html());
			spaceID++;

		}
		back.setTitle(sbTitle.toString());
		back.setContent(sb.toString());

		return back;
	}

	public static Element getTotalPageOfForum(Document docHTML, String txtUrl, String cssDivListChapter,
			String pagingPattern, JLabel lblStatus, JTextArea txtLog) throws IOException {
		String totalPageRegex = "";
		String totalPageCss = cssDivListChapter;
		String pageingPatternTmp = "";
		Element listChapter = docHTML.createElement("div");

		lblStatus.setText("Leeching total page on forum...");

		// handing totalPageCss
		if (totalPageCss.contains("$")) {
			totalPageCss = cssDivListChapter.substring(0, cssDivListChapter.indexOf("$"));
			totalPageRegex = cssDivListChapter.substring(cssDivListChapter.indexOf("$") + 1);
		}
		int totalPageInt = 1;

		// handing get totalPage
		String lastPageLink = docHTML.select(totalPageCss).first().attr("href");
		Pattern pattern = Pattern.compile(totalPageRegex);
		Matcher matcher = pattern.matcher(lastPageLink);
		// found number that is totalPage(between string)
		if (matcher.find()) {
			try {
				totalPageInt = Integer.parseInt(matcher.group(0).replaceAll("\\D", ""));

				txtLog.append("Total Page: " + totalPageInt + "\r\n");
				txtLog.append("Add link : " + txtUrl + "\r\n");

				if (pagingPattern.contains("$"))
					pageingPatternTmp = pagingPattern.substring(0, pagingPattern.indexOf("$"));

				// add link eachpage.
				listChapter.appendChild(docHTML.createElement("a").attr("href", txtUrl));

				for (int i = 1; i < totalPageInt; i++) {
					String urlTemp = txtUrl + pageingPatternTmp + (i + 1);
					if (pagingPattern.contains("{")) {

						if (pageingPatternTmp.contains("-")) {
							urlTemp = UrlHandler.getPagePatternUrl(pagingPattern, txtUrl,
									pageingPatternTmp.replaceFirst("\\{[\\w\\W]*\\}", String.valueOf(i)));
						} else
							urlTemp = UrlHandler.getPagePatternUrl(pagingPattern, txtUrl,
									pageingPatternTmp.replaceFirst("\\{\\w*\\}", String.valueOf(i + 1)));
					}
					listChapter.appendChild(docHTML.createElement("a").attr("href", urlTemp));

					lblStatus.setText("Add link : " + (urlTemp.length() > 30 ? urlTemp.substring(0, 30) : urlTemp));
					txtLog.append("Add link : " + urlTemp + "\r\n");

				}
			} catch (NumberFormatException e) {
				totalPageInt = 1;
				e.printStackTrace();
			}
		}
		return listChapter;

	}
}
