package mkgethtml;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import mkgethtml.Enumeration.EnumConfigKey;
import models.Chapter;
import models.LoginInfo;
import models.PageConfig;
import resource.text.Messages;
import utils.CommonValue;
import utils.InstallCert;
import utils.IpHandler;
import utils.UrlHandler;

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
	 * remove all unneeded content from html page by htmlTAG or string
	 * 
	 * @param doc
	 *            {@link Document} Document want to remove
	 * @param cssRemoveContent
	 *            {@link String} contains htmlTAG,cssSelector, string content
	 * @return a {@link Document} after remove
	 * @author mkbyme Jun 30, 2017
	 */
	public static Document filterHtml(Document doc, String cssRemoveContent) {
		String[] listFilter;
		try {
			listFilter = cssRemoveContent.split(";");
			for (String str : listFilter) {
				if (!str.isEmpty()) {
					if (isHtmlAttr(str)) {
						String attrName = str.substring(str.indexOf("[") + 1, str.length() - 1);
						doc.select(str).removeAttr(attrName);
					} else {
						doc.select(str).remove();
					}
				}
			}
		} catch (Exception e1) {
			System.out.println(e1.getMessage());
		}
		return doc;

	}

	/**
	 * 
	 * @param e
	 * @param cssRemoveContent
	 * @return
	 * @author mkbyme Jun 30, 2017
	 */
	public static Elements filterHtml(Elements e, String cssRemoveContent) {
		if (cssRemoveContent != null) {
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
						} else {
							e.select(str).remove();
						}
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
		}
		return e;
	}

	/**
	 * give a Chapter obj contain title and content of chapter story
	 *
	 * @param chapterUrl
	 *            - should check normalize Path if PageConfig is not absoluted
	 *            link
	 * @param cssChapterTitle
	 * @param cssChapterContent
	 * @param isEnableChapterSign
	 * @param isUseJsoupGet
	 * @return models.Chapter
	 * @throws IOException
	 */
	public static Chapter getChapterTitleAndContent(int id, String chapterUrl, String cssChapterTitle,
			String cssChapterContent, String cssRemoveContent, Boolean isEnableChapterSign, Boolean isUseJsoupGet)
			throws IOException {
		Chapter back = new Chapter();

		Document htmlPage = null;

		String html = getHtmlStringFromURLbyCharset(chapterUrl, isUseJsoupGet);
		if (html.isEmpty()) {
			return back;
		}

		htmlPage = Jsoup.parse(html, Config.get(EnumConfigKey.ENCODING).toString());
		// check and checkVip content
		VipContentLeech.LeechVipContent(htmlPage, chapterUrl, cssChapterTitle, cssChapterContent, isEnableChapterSign, isUseJsoupGet);
		Boolean bIsHasCapcha = checkIsHasGoogleCapchaBlock(htmlPage, chapterUrl);
		// not has capcha then download
		if (!bIsHasCapcha) {

			Elements content = htmlPage.select(cssChapterContent);

			if (content == null) {
				return back;
			}

			// chapter title
			if (isEnableChapterSign) {
				if (htmlPage.select(cssChapterTitle).size() == 0) {
					back.setTitle(CommonValue.getChapterNameWithSignal(id + 1, ""));
				} else {
					back.setTitle(CommonValue.getChapterNameWithSignal(id + 1,
							htmlPage.select(cssChapterTitle).first().text().trim()));
				}
			} else if (!cssChapterTitle.isEmpty() && !htmlPage.select(cssChapterTitle).isEmpty()) {
				back.setTitle(htmlPage.select(cssChapterTitle).first().text().trim());
			} else {
				back.setTitle("");
			}

			// get list img
			Elements imgs = content.select("img");

			htmlPage.children().stream().close();

			StringBuilder sb = new StringBuilder();
			int startPos = 0, lastPos = -1;

			sb.append(content.html());

			for (int i = 0; i < imgs.size(); i++) {
				lastPos = sb.indexOf("<img", startPos);
				String strInsert = String.format(Messages.getGlobalString("log.viewImageOfChapter"),
						imgs.get(i).attr("src").toString(), (i + 1));
				if (lastPos > -1) {
					sb.insert(lastPos, strInsert);
				}

				startPos = lastPos + strInsert.length() + 10;
			}

			// cast content modifired to Node
			content.html(sb.toString());

			// remove unwanted content
			content = filterHtml(content, cssRemoveContent);

			if (imgs.size() > 0) {
				back.setContent(CommonValue.getIDandTitleString(id, back.getTitle())
						+ Messages.getGlobalString("log.chapterHasImage") + content.html());
			} else {
				// System.out.println(content.html());
				back.setContent(CommonValue.getIDandTitleString(id, back.getTitle()) + content.html());
			}
		} else {
			back.setIsHasCapchaBlock(bIsHasCapcha);
		}
		return back;

	}

	/**
	 * custom content before parse to keep formatting in some page using text
	 * format
	 * 
	 * @param html
	 *            - html String
	 * @param url
	 *            - url get content
	 * @return
	 */
	public static StringBuilder customHtmlStringBeforeParse(StringBuilder html, String url) {
		if (url.contains("truyen.tangthuvien")) {
			int start = 0, end = 0;
			start = html.indexOf("box-chap");
			if (start > 0) {
				start += 10;
				end = html.indexOf("</div>", start);
			}
			if (start > 0 && end > 0) {
				String content = html.subSequence(start, end).toString();

				content = content.replaceAll("\\r|\\n", "<br>");

				html.replace(start, end, "");
				html.insert(start, content);
			}
		}
		return html;
	}

	/**
	 * @param url
	 *            - link of chapter want to get with encoding from Config
	 * @param isUseJsoupGet
	 * @return string of html site
	 * @throws IOException
	 */
	public static String getHtmlStringFromURLbyCharset(String url, Boolean isUseJsoupGet) {
		String back = "";

		try {
			URL u = new URL(url);
			// get cookies
			LoginInfo loginInfo = Config.getLoginInfoByPageCode(u.getHost());
			if (isUseJsoupGet) {
				Map<String, String> cookiesMap = new HashMap<>();
				if (loginInfo != null) {
					cookiesMap = UrlHandler.getCookiesMap(loginInfo.getCookies());
				}

				Document docHTML = null;
				docHTML = Jsoup.connect(url).userAgent(CommonValue.USER_AGENT).timeout(CommonValue.TIME_OUT * 1000)
						.cookies(cookiesMap).get();
				docHTML.outputSettings().charset(Config.get(EnumConfigKey.ENCODING).toString());
				back = docHTML.html();
			} else {

				InputStream is = null;
				HttpURLConnection conn = null;
				int respondCode = 0;

				conn = (HttpURLConnection) u.openConnection();
				conn.setRequestProperty("User-Agent", CommonValue.USER_AGENT);
				// gen a random ip to passing
				if (url.contains("truyencv")) {
					conn.setRequestProperty("X-Forwarded-For", IpHandler.getNewIPAddress());
				}
				// gen a random ip to passing
				if (url.contains("wikidich")) {
					conn.setRequestProperty("Host", "wikidich.com");
				}
				// set cookies
				if (loginInfo != null) {
					conn.setRequestProperty("Cookie", loginInfo.getCookies());
				}

				conn.connect();
				respondCode = conn.getResponseCode();

				if (respondCode == 301) {
					String redirect = conn.getHeaderField("Location");
					conn.disconnect();
					if (redirect.startsWith("https://")) {
						conn = (HttpsURLConnection) new URL(redirect).openConnection();
					} else {
						conn = (HttpURLConnection) new URL(redirect).openConnection();
					}
					// setup request
					conn.setConnectTimeout(CommonValue.TIME_OUT * 1000);
					conn.setRequestProperty("User-Agent", CommonValue.USER_AGENT);
					// gen a random ip to passing
					if (url.contains("truyencv")) {
						conn.setRequestProperty("X-Forwarded-For", IpHandler.getNewIPAddress());
					}
					// gen a random ip to passing
					if (url.contains("wikidich")) {
						conn.setRequestProperty("Host", "wikidich.com");
					}
				}
				is = conn.getInputStream();

				BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"));// Config.get(EnumConfigKey.ENCODING).toString()));
				String tempReader = "";
				StringBuilder sb = new StringBuilder();
				// get respond content.
				while ((tempReader = br.readLine()) != null) {
					sb.append(tempReader);
					sb.append("\n");
				}

				br.close();

				if (conn != null) {
					conn.disconnect();
				}
				sb = customHtmlStringBeforeParse(sb, url);
				back = sb.toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return back;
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
		for (int i = 0; i < arrSpecString.length; i++) {
			if (!arrSpecString[i].isEmpty()) {
				String[] arrTemp = arrSpecString[i].split("=");
				arrListSpec.add(arrTemp[1].toLowerCase());
			}
		}
		if (arrListSpec.size() < 1) {
			arrListSpec.add("0");
			arrListSpec.add("n");
		}

		return arrListSpec;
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

	/**
	 * dectect that document are downloading has google capcha or not
	 * 
	 * @param document
	 * @return true if has
	 * @author mkbyme Jul 1, 2017
	 */
	private static Boolean checkIsHasGoogleCapchaBlock(Document document, String sHostName) {
		Boolean bIsHasCapcha = false;
		if (document != null && sHostName.contains("truyencv")) {

			Elements e = document.select("body");
			if (e != null) {
				String sHtmlContent = e.html();
				if (sHtmlContent.indexOf("recaptcha") > 0) {
					bIsHasCapcha = true;
				}
			}
		}
		return bIsHasCapcha;
	}

}
