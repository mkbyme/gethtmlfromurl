package utils;

import java.io.IOException;
import java.util.HashMap;

public class GetFileContent {
	public static String getStringContentFromURI(String url) {

		HashMap<String, String> headers = new HashMap<>();
		headers.put("Referer", "http://requestmaker.com/");
		String urlParameters = "url=" + url + "&string=&type=GET";
		String back = "";

		try {
			back = mkgethtml.GetHtmlCsMix.getContentFromAjaxRequest("http://requestmaker.com/requester.php",
					urlParameters, headers);
		} catch (IOException e) {

			e.printStackTrace();
		}
		String arr[] = back.split("\n\r", 3);
		if (arr.length == 3)
			return arr[2];
		return back;
	}
}
