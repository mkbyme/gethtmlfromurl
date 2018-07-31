package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.PatternSyntaxException;

public class UrlHandler {
	/**
	 * @param eval
	 *            (math String)
	 * @return 0 if not fine.
	 */
	public static int eval(String eval) {
		String arr[];
		if (eval.contains("-")) {
			arr = eval.split("-");
			return Integer.parseInt(arr[0]) - Integer.parseInt(arr[1]);
		} else if (eval.contains("+")) {
			arr = eval.split("+");
			return Integer.parseInt(arr[0]) + Integer.parseInt(arr[1]);
		} else {
			return Integer.parseInt(eval);
		}

	}

	public static String getHostFromPattern(String cssQuery, String storyUrl) {
		// if has ; signal -> do this
		if (cssQuery.contains(";")) {

			String hostPattern = cssQuery.split("\\;")[1];
			if (hostPattern.toUpperCase().contains("R")) {
				String arrHostPatternAndValue[] = hostPattern.split("\\&");
				if (arrHostPatternAndValue.length > 1) {
					String regex = arrHostPatternAndValue[0].split("\\=")[1];
					String replacement = "";
					if (arrHostPatternAndValue.length > 2) {
						replacement = arrHostPatternAndValue[1].split("\\=")[1];
					}

					return storyUrl.replaceAll(regex, replacement);
				}
			}
		}

		return cssQuery;
	}

	/**
	 * Use for page pattern replacement
	 * 
	 * @param pagePattern
	 * @param storyUrl
	 * @param replacment
	 * @return
	 */
	public static String getPagePatternUrl(String pagePattern, String storyUrl, String replacment) {
		if (pagePattern.contains(";")) {
			String pattern = getHostFromPattern(pagePattern, storyUrl);
			pattern += replacment;// = normalizeHostAndPath(pattern,
									// replacment);
			return pattern;
		} else {
			return normalizeHostAndPath(storyUrl, replacment);
		}
	}

	public static String normalizeHost(String host) {
		if (host.startsWith("//")) {
			host = host.substring(2);
		}
		if (!host.startsWith("http")) {
			host = "http://" + host;
		}
		if (host.endsWith("/")) {
			return host.substring(0, host.length() - 1);
		}
		return host;
	}

	public static String normalizeHostAndPath(String host, String path) {
		host = host.trim();
		path = path.trim();
		if (!host.startsWith("http")) {
			host = "http://" + host;
		}
		if (host.endsWith("/")) {
			host = host.substring(0, host.length() - 1);
		}
		if (!path.startsWith("/")) {
			path = "/" + path;
		}
		return host + path;
	}

	public static String normalizePath(String path) {
		if (path.startsWith("/")) {
			return path;
		}
		return "/" + path;
	}

	/**
	 * Convert string cookies into map, using for jsoup
	 * 
	 * @param cookiesString
	 * @return Map Cookie
	 */
	public static Map<String, String> getCookiesMap(String cookiesString) {
		Map<String, String> ret = new HashMap<>();
		if (cookiesString != null && !cookiesString.isEmpty()) {

			try {
				String[] arr = cookiesString.split(";");
				for (String string : arr) {
					String[] keyValue = string.split("=");
					if (keyValue.length > 1) {
						ret.put(keyValue[0], keyValue[1]);
					}
				}
			} catch (PatternSyntaxException | IndexOutOfBoundsException | NullPointerException e) {
				e.printStackTrace();
			}

		}
		return ret;

	}

}
