package mkgethtml;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import models.LoginInfo;
import utils.UrlHandler;

/**
 * check and leech vip content
 * 
 * @author nxcuo
 *
 */
public class VipContentLeech {
	/**
	 * leech vip content
	 * 
	 * @param document
	 * @param url
	 */
	public static void LeechVipContent(Document document, String url, String cssChapterTitle, String cssChapterContent,
			Boolean isEnableChapterSign, Boolean isUseJsoupGet) {
		if (document != null) {
			URL u = null;
			String pageCode = "";
			try {
				u = new URL(url);
				pageCode = u.getHost();
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
			LoginInfo loginInfo = Config.getLoginInfoByPageCode(pageCode);
			// check login
			Boolean isLogin = loginInfo != null ? (!loginInfo.getCookies().isEmpty() ? true : false) : false;
			if (!pageCode.isEmpty() && isLogin) {
				switch (pageCode) {
				case "truyenyy.com":
					leechTruyenYYVipContent(document, u, loginInfo, cssChapterTitle, cssChapterContent,
							isEnableChapterSign, isUseJsoupGet);
					break;

				default:
					break;
				}

			}

		}
	}

	/**
	 * leech vip conten from truyenyy.com
	 * 
	 * @param document
	 * @param url
	 */
	private static void leechTruyenYYVipContent(Document document, URL url, LoginInfo loginInfo, String cssChapterTitle,
			String cssChapterContent, Boolean isEnableChapterSign, Boolean isUseJsoupGet) {
		try {
			Element hasVipContent = document.getElementById("vip-content-placeholder");
			if (hasVipContent != null) {
				String chapterId = document.select("#id_chap_content script").first().html();
				int beginIndex = -1, endIndex = -1;
				beginIndex = chapterId.indexOf("$.get(\"");
				endIndex = chapterId.indexOf("\")", beginIndex);
				beginIndex += "$.get(\"".length();
				String chapterAjaxURLContent = chapterId.substring(beginIndex, endIndex);

				if (!chapterAjaxURLContent.isEmpty()) {
					String requestUrl = UrlHandler.normalizeHostAndPath(url.getHost(), chapterAjaxURLContent);
					requestUrl = requestUrl.replace("http", "https");

					HashMap<String, String> requestHeaders = new HashMap<>();
					requestHeaders.put("Cookie", loginInfo.getCookies());
					String result = GetHtmlCss.getHtmlStringFromURLbyCharset(requestUrl, false);
					if (result != null && !result.isEmpty()) {
						beginIndex = result.indexOf("<body>");
						beginIndex += "<body>".length();
						endIndex = result.indexOf("</body>");
						result = result.substring(beginIndex, endIndex);
						result = result.replace("\\n", "");
						hasVipContent.html(result);
					}
				}
			}
		} catch (IndexOutOfBoundsException e) {
			e.printStackTrace();
		}

		catch (Exception e) {
			e.printStackTrace();
		}

	}
}
