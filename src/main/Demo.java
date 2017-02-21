package main;

import java.util.HashMap;

import utils.CommandValue;

public class Demo {
	@SuppressWarnings("unused")
	public static void main(String agrs[]) throws Exception {
		String urlLink = "https://sourceforge.net/projects/gethtmlfromurl/best_release.json";
		String css = ".postcontent";
		String cssDivListChapter = ".first_last > a$\\d+\\?";
		String pagingPattern = "/page$replace= &with=";
		// System.out.println(System.getenv("PATH"));
		// System.out.println(System.getProperty("OS"));
		// System.getProperties().forEach((name, value) -> {
		// System.out.println(name + " : " + value);
		// });
		String configData = CommandValue.getDownloadLinkConfigFile();
		HashMap<String, String> headers = new HashMap<>();
		headers.put("Referer", "http://requestmaker.com/");
		String urlParameters = "url=https://sourceforge.net/projects/gethtmlfromurl/best_release.json&string=&type=GET";
		String param2="url="+configData+"&string=&type=GET";
		String s = mkgethtml.GetHtmlCsMix.getContentFromAjaxRequest("http://requestmaker.com/requester.php",
				param2, headers);
		System.out.println(s);

	}
}
