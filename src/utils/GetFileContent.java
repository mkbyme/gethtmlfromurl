package utils;

import java.io.IOException;
import java.util.HashMap;

import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class GetFileContent {
	public static String getStringContentFromURI(String url) {

		HashMap<String, String> headers = new HashMap<>();
		headers.put("Referer", "https://www.codepunker.com/tools/http-requests");
		headers.put("Cookie", "CODPUNKERSESS=0o81t9qt5dero42811pqav0oe2; _ga=GA1.2.610789941.1490671424; _gat=1");
		headers.put("Accept", "*/*");
		String urlParameters = "execute=executeRequest&url=" + url
				+ "&method=GET&csrf=7jpa9nazxzzbrdggyyrcs8braqjwol2e";
		String back = "";

		try {
			back = mkgethtml.GetHtmlCsMix.getContentFromAjaxRequest("https://www.codepunker.com/tools/http-requests",
					urlParameters, headers);
			back = new JSONObject(back).getString("response");
			
			back = back.replace("\r\n", "$$$");
			
			Document doc = Jsoup.parse(back);

			back = doc.select("body").text().replace("$$$", "\r\n");

		} catch (IOException | JSONException e) {

			e.printStackTrace();
		}
		return back;
	}

	public static void main(String[] args) {
		System.out.println(getStringContentFromURI("https://sourceforge.net/projects/gethtmlfromurl/best_release.json"));
		System.out.println(getStringContentFromURI("http://master.dl.sourceforge.net/project/gethtmlfromurl/NEWS.txt"));
	}
}
