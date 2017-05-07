package mkgethtml;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

import javax.net.ssl.SSLHandshakeException;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import mkgethtml.Enumeration.EnumConfigKey;
import models.Chapter;
import models.PageConfig;
import utils.CommonValue;
import utils.InstallCert;

/**
 * @author Adminz
 *
 */
/**
 * @author Adminz
 *
 */
/**
 * @author Adminz
 *
 */
public class GetHtmlCss {

	public static String getRespondLocation(String url) throws IOException, SSLHandshakeException {

		URL u;
		HttpURLConnection huc;
		u = new URL(url);

		huc = (HttpURLConnection) u.openConnection();
		huc.setRequestMethod("GET");
		try {
			huc.connect();
		} catch (SSLHandshakeException e) {
			try {
				InstallCert.main(new String[] { u.getHost() });
				huc.connect();
				throw new Exception();
			} catch (Exception e1) {
				throw new SSLHandshakeException(e.getMessage());
			}
		}

		return huc.getURL().toString();
	}

	/**
	 * provide to get number of chapter on 1 page of site
	 *
	 * @param listTagAUrl
	 *            - HTML Element get all link of chapter on page
	 * @param cssQuerryGetListChapterUrl
	 *            - select div or container store list chapter
	 * @return an Array of String contain all chapter's URL on 1 page.
	 * @throws IOException
	 */
	public static ArrayList<String> getListChaptersOnPage(Element listTagAUrl) throws IOException {
		ArrayList<String> listChapter = new ArrayList<>();
		listTagAUrl.select("a").forEach((a) -> {
			listChapter.add(a.attr("href").toString());
		});

		return listChapter;
	}

	/**
	 * @param url
	 *            - link of chapter want to get with encoding from Config
	 * @return string of html site
	 * @throws IOException
	 */
	public static String getHtmlStringFromURLbyCharset(String url) {
		String back = "";
		try {
			URL u = new URL(url);
			InputStream is = null;
			HttpURLConnection conn = null;
			int respondCode = 0;

			conn = (HttpURLConnection) u.openConnection();

			conn.setConnectTimeout(CommonValue.TIME_OUT * 1000);
			conn.setRequestProperty("User-Agent", CommonValue.USER_AGENT);
			conn.connect();
			respondCode = conn.getResponseCode();

			if (respondCode == 301) {
				String redirect = conn.getHeaderField("Location");
				conn.disconnect();
				conn = (HttpURLConnection) new URL(redirect).openConnection();
			}
			is = conn.getInputStream();

			BufferedReader br = new BufferedReader(
					new InputStreamReader(is, Config.get(EnumConfigKey.ENCODING).toString()));
			String tempReader = "";
			StringBuilder sb = new StringBuilder();
			// get respond content.
			while ((tempReader = br.readLine()) != null) {
				sb.append(tempReader);
				sb.append("\n");
			}

			br.close();

			if (conn != null)
				conn.disconnect();

			return sb.toString();
		} catch (Exception e) {

		}
		return back;
	}

	/**
	 * give a Chapter obj contain title and content of chapter story
	 *
	 * @param chapterUrl
	 *            - should check normalize Path if PageConfig is not absoluted
	 *            link
	 * @param cssChapterTitle
	 * @param cssChapterContent
	 * @return models.Chapter
	 * @throws IOException
	 */
	public static Chapter getChapterTitleAndContent(int id, String chapterUrl, String cssChapterTitle,
			String cssChapterContent, String cssRemoveContent, Boolean isEnableChapterSign) throws IOException {
		Chapter back = new Chapter();

		Document htmlPage = null;

		String html = getHtmlStringFromURLbyCharset(chapterUrl);
		if (html.isEmpty())
			return back;

		htmlPage = Jsoup.parse(html, Config.get(EnumConfigKey.ENCODING).toString());

		Elements content = htmlPage.select(cssChapterContent);

		if (content == null)
			return back;

		// chapter title
		if (isEnableChapterSign) {
			if (htmlPage.select(cssChapterTitle).size() == 0)
				back.setTitle(CommonValue.getChapterNameWithSignal(id + 1, ""));
			else
				back.setTitle(CommonValue.getChapterNameWithSignal(id + 1,
						htmlPage.select(cssChapterTitle).first().text().trim()));
		} else if (!htmlPage.select(cssChapterTitle).isEmpty())
			back.setTitle(htmlPage.select(cssChapterTitle).first().text().trim());
		else
			back.setTitle("");

		// get list img
		Elements imgs = content.select("img");

		htmlPage.children().stream().close();

		StringBuilder sb = new StringBuilder();
		int startPos = 0, lastPos = -1;

		sb.append(content.html());

		for (int i = 0; i < imgs.size(); i++) {
			lastPos = sb.indexOf("<img", startPos);
			String strInsert = "<a target=\"_self\" class=\"chapter-img\" href=\"" + imgs.get(i).attr("src").toString()
					+ "\">" + "Xem ảnh " + (i + 1) + " của chương.</a><br/>";
			if (lastPos > -1) {
				sb.insert(lastPos, strInsert);
			}

			startPos = lastPos + strInsert.length() + 10;
		}

		// cast content modifired to Node
		content.html(sb.toString());

		// remove unwanted content
		content =

				filterHtml(content, cssRemoveContent);

		if (imgs.size() > 0) {
			back.setContent(CommonValue.getIDandTitleString(id, back.getTitle())
					+ "<p style=\"font-size:8pt\"><i>*Chương có nội dung hình ảnh</t></p>" + content.html());
		} else
			back.setContent(CommonValue.getIDandTitleString(id, back.getTitle()) + content.html());

		return back;

	}

	public static Elements filterHtml(Elements e, String cssRemoveContent) {
		String strContentFilter = "", strRemoveContentX = cssRemoveContent;
		int iStart = cssRemoveContent.indexOf('"');
		int iEnd = cssRemoveContent.lastIndexOf('"');
		if (iStart > -1 && iEnd > -1) {
			strContentFilter = cssRemoveContent.substring(iStart + 1, iEnd);
			strRemoveContentX = cssRemoveContent.substring(0, iStart - 1) + cssRemoveContent.substring(iEnd + 1);
		}
		// remove unwanted content
		String[] listFilter;
		try {
			listFilter = strRemoveContentX.split(";");
			for (String str : listFilter) {
				if (!str.isEmpty()) {
					if (isHtmlAttr(str)) {
						String attrName = str.substring(str.indexOf("[") + 1, str.length() - 1);
						e.select(str).removeAttr(attrName);
					} else
						e.select(str).remove();
				}
			}
			if (!strContentFilter.isEmpty()) {
				String[] listFilterStr = strContentFilter.split(",");

				String sb = e.html();
				for (String str : listFilterStr) {
					sb = sb.replace(str, "");
				}
				e.html(sb.toString());
			}

		} catch (Exception e1) {
			System.out.println(e1.getMessage());
		}
		return e;
	}

	public static Document filterHtml(Document doc, String cssRemoveContent) {
		String[] listFilter;
		try {
			listFilter = cssRemoveContent.split(";");
			for (String str : listFilter) {
				if (!str.isEmpty()) {
					if (isHtmlAttr(str)) {
						String attrName = str.substring(str.indexOf("[") + 1, str.length() - 1);
						doc.select(str).removeAttr(attrName);
					} else
						doc.select(str).remove();
				}
			}
		} catch (Exception e1) {
			System.out.println(e1.getMessage());
		}
		return doc;

	}

	/**
	 * give us know when is the last page of urlsite
	 *
	 * @param listTagAUrl
	 *            - HTML Element get all link of chapter on page
	 * @param urlFisrtPage
	 *            - some website will redirect to the firstpage when we over
	 *            size paging
	 * @param urlLastPage
	 *            - some website will redirect to the lastpage when we over size
	 *            paging
	 * @param p
	 *            - PageConfig store all we need to know THAT SITE will use
	 *            URLFIRSTPAGE or URLLASTPAGE or EMPTY_PAGE see more in
	 *            MkEnum.OverPageCountState
	 * @return true if we over load paging size.
	 */
	public static Boolean checkPageFound(Element listTagAUrl, String firstChapterLink, String lastChapterLink,
			PageConfig p) {
		int size = listTagAUrl.select("a").size();
		String chapterLinkToCompare = "";

		// with page doesn't support this
		if (p.getOverMaxSizePageCountState() == Enumeration.OverMaxSizePageCountState.MOVE_TO_PAGE_WITHOUT_CHAPTER_LIST) {

			return size < 1;
		}

		// page support redirect when error(overload page count)
		if (p.getOverMaxSizePageCountState() == Enumeration.OverMaxSizePageCountState.MOVE_TO_LAST) {
			chapterLinkToCompare = listTagAUrl.select("a").eq(size - 1).attr("href").toString();
			return chapterLinkToCompare.equalsIgnoreCase(lastChapterLink);

		} else {
			chapterLinkToCompare = listTagAUrl.select("a").eq(0).attr("href").toString();
			return chapterLinkToCompare.equalsIgnoreCase(firstChapterLink);
		}
	}

	/**
	 * Use for querySelectorAll(only)
	 * 
	 * @param cssQueryListChapter
	 *            -
	 * @param specString
	 *            - special to detemine range of list {start=0&end=n}
	 * @return arrList - {arr[0] is start value, arr[1] is end value}
	 */
	public static ArrayList<String> getSpecialStringFromQuery(String cssQueryListChapter) {

		String specString = cssQueryListChapter.split("[\\{\\}]")[1];

		String[] arrSpecString = specString.split("&");
		ArrayList<String> arrListSpec = new ArrayList<>();
		// remove empty entries
		for (int i = 0; i < arrSpecString.length; i++)
			if (!arrSpecString[i].isEmpty()) {
				String[] arrTemp = arrSpecString[i].split("=");
				arrListSpec.add(arrTemp[1].toLowerCase());
			}
		if (arrListSpec.size() < 1) {
			arrListSpec.add("0");
			arrListSpec.add("n");
		}

		return arrListSpec;
	}

	/**
	 * Use for querySelectorAll(only)
	 * 
	 * @param el
	 *            - Elemenst (list Element form querySelectorAll)
	 * @param cssQueryListChapter
	 * @param specialList
	 *            - arrList(start, end)
	 * @return - Element listTagAUrl
	 */
	public static Element getListTagAUrlSpecialCssQuery(Document doc, String cssQueryListChapter,
			ArrayList<String> specialList) {

		ArrayList<Element> list = doc.select(cssQueryListChapter).select("a");
		int start, end;
		try {
			start = Integer.parseInt(specialList.get(0));
			end = UrlHandler.eval(specialList.get(1).replace("n", String.valueOf(list.size())));
		} catch (Exception e) {
			start = 0;
			end = list.size();
		}

		Element listTagAUrl = doc.createElement("div");
		for (int i = start; i < end; i++) {
			listTagAUrl.appendChild(list.get(i));
		}

		return listTagAUrl;
	}

	/**
	 * Check html Tag is tag or attribute
	 * 
	 * @param tagToCheck
	 * @return {@link Boolean} true if it is attribute
	 */
	public static Boolean isHtmlAttr(String tagToCheck) {
		return tagToCheck.trim().startsWith("[");
	}

}
