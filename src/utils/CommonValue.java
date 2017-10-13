package utils;

import java.io.File;
import java.util.ResourceBundle;

import mkgethtml.Config;
import mkgethtml.Enumeration.EnumConfigKey;

public class CommonValue {
	static String HTML_HEAD_O = "";
	static String HTML_HEAD_C = "";
	static String HTML_C = "";
	static String HTML_ANCHOR_O = "";
	static String HTML_ANCHOR_C = "";
	static String HTML_ID_O = "";
	static String HTML_ID_C = "";
	static String unnameChapter = "Chapter ";
	static String signalChapterBegin = "MKI";
	static String HTML_EBOOK_O = "";
	static String HTML_EBOOK_CREATOR_O = "";
	static String HTML_EBOOK_P_C = "";
	static String HTML_EBOOK_CONVERTER_O = "";
	static String HTML_EBOOK_STORY_O = "";
	static String HTML_EBOOK_AUTHOR_O = "";
	static String HTML_EBOOK_STATUS_O = "";
	static String HTML_EBOOK_SOURCE_O = "";
	static String HTML_EBOOK_INTRO_O = "";
	static String HTML_EBOOK_C = "";

	static Boolean isInit = false;
	static ResourceBundle bundle;

	public static String sourceForceDirectLink = "http://master.dl.sourceforge.net/project/gethtmlfromurl/";
	public static String releaseJSONLink = "https://sourceforge.net/projects/gethtmlfromurl/best_release.json";
	public static String configDataPath = "ghfuConfig.data";
	public static String appTitle = "GetTextFromHtml-V";
	public static String appVersion = "1.4.0";

	public static int TIME_OUT = 30;
	public static int SLEEP_TIME = 25;

	public static String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) coc_coc_browser/61.4.120 Chrome/55.4.2883.120 Safari/537.36";

	public static void AutoConfigCharsetForDownload() {

	}

	public static String getAnchorIDandTitle(int anchorID, String title) {
		return HTML_ANCHOR_O + anchorID + "\">" + title + HTML_ANCHOR_C;
	}

	public static File getAppJARFile() {
		return new File(System.getProperty("java.class.path"));
	}

	public static String getAppName() {
		return appTitle + appVersion;
	}

	public static String getChapterNameWithSignal(int id, String title) {
		if (title.trim().isEmpty()) {
			return signalChapterBegin + id + " " + unnameChapter + id;
		}
		return signalChapterBegin + id + " " + title;
	}

	public static String getDownloadLinkConfigFile() {
		return sourceForceDirectLink + configDataPath;
	}

	public static String getEbookAuthorHTML(String author) {
		return HTML_EBOOK_AUTHOR_O + author + HTML_EBOOK_P_C;
	}

	public static String getEbookConverterHTML(String converterName) {
		return HTML_EBOOK_CONVERTER_O + converterName + HTML_EBOOK_P_C;
	}

	public static String getEbookCreatorHTML(String creatorName) {
		return HTML_EBOOK_CREATOR_O + creatorName + HTML_EBOOK_P_C;
	}

	public static String getEbookDescriptionHTML(String info) {
		return HTML_EBOOK_INTRO_O + info + HTML_EBOOK_P_C;
	}

	public static String getEbookInfoClose() {
		return HTML_EBOOK_C;
	}

	public static String getEbookInfoOpen() {
		return HTML_EBOOK_O;
	}

	public static String getEbookSourceHTML(String source) {
		return HTML_EBOOK_SOURCE_O + source + HTML_EBOOK_P_C;
	}

	public static String getEbookStatusHTML(String status) {
		return HTML_EBOOK_STATUS_O + status + HTML_EBOOK_P_C;
	}

	public static String getEbookStoryNameHTML(String storyName) {
		return HTML_EBOOK_STORY_O + storyName + HTML_EBOOK_P_C;
	}

	public static String getHtmlCloseString() {
		return HTML_C;
	}

	public static String getHtmlOpenString(String title) {
		return HTML_HEAD_O + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset="
				+ Config.get(EnumConfigKey.ENCODING) + "\" />" + "<title>" + title + "Created with " + getAppName()
				+ " Written by Mkbyme" + HTML_HEAD_C + "<style>body{line-height:"
				+ Config.get(EnumConfigKey.LINE_HEIGHT) + "pt;}</style>";
	}

	public static String getIDandTitleString(int id, String title) {
		return HTML_ID_O + id + "\">" + title + HTML_ID_C;
	}

	public static String getJarPath() {
		return Config.class.getProtectionDomain().getCodeSource().getLocation().getHost();
	}

	public static int getNumThread() {
		return (int) Config.get(EnumConfigKey.MAXCONNECTION);
	}

	// Before using Method of CommandValue has STRING LOAD FROM FILE
	// Should call this method 1st
	public static void initValue() {
		bundle = ResourceBundle.getBundle("utils.commandValue");
		HTML_HEAD_O = bundle.getString("HTML_HEAD_O");
		HTML_HEAD_C = bundle.getString("HTML_HEAD_C");
		HTML_C = bundle.getString("HTML_C");
		HTML_ANCHOR_O = bundle.getString("HTML_ANCHOR_O");
		HTML_ANCHOR_C = bundle.getString("HTML_ANCHOR_C");
		HTML_ID_O = bundle.getString("HTML_ID_O");
		HTML_ID_C = bundle.getString("HTML_ID_C");

		HTML_EBOOK_O = bundle.getString("HTML_EBOOK_O");

		HTML_EBOOK_CREATOR_O = bundle.getString("HTML_EBOOK_CREATOR_O");
		HTML_EBOOK_P_C = bundle.getString("HTML_EBOOK_P_C");
		HTML_EBOOK_CONVERTER_O = bundle.getString("HTML_EBOOK_CONVERTER_O");
		HTML_EBOOK_SOURCE_O = bundle.getString("HTML_EBOOK_SOURCE_O");
		HTML_EBOOK_AUTHOR_O = bundle.getString("HTML_EBOOK_AUTHOR_O");
		HTML_EBOOK_STORY_O = bundle.getString("HTML_EBOOK_STORY_O");
		HTML_EBOOK_STATUS_O = bundle.getString("HTML_EBOOK_STATUS_O");
		HTML_EBOOK_INTRO_O = bundle.getString("HTML_EBOOK_INTRO_O");

		HTML_EBOOK_C = bundle.getString("HTML_EBOOK_C");
		// Download Settings
		try {
			TIME_OUT = (int) Config.get(EnumConfigKey.TIME_OUT);
			SLEEP_TIME = (int) Config.get(EnumConfigKey.SLEEP_TIME);
		} catch (NullPointerException e) {
			Config.put(EnumConfigKey.TIME_OUT, TIME_OUT);
			Config.put(EnumConfigKey.SLEEP_TIME, SLEEP_TIME);
		}

	}

	public static void updateDownloadConfig(int timeOut, int sleepTime) {
		TIME_OUT = timeOut;
		SLEEP_TIME = sleepTime;
		Config.put(EnumConfigKey.TIME_OUT, TIME_OUT);
		Config.put(EnumConfigKey.SLEEP_TIME, SLEEP_TIME);
		Config.saveConfig();
	}
}
