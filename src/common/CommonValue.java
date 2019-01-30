package utils;

import java.io.File;
import java.util.ResourceBundle;

import mkgethtml.Config;
import mkgethtml.Enumeration;
import mkgethtml.Enumeration.EnumConfigKey;

public class CommonValue {
	static String HTML_HEAD_O = "";
	static String HTML_HEAD_C = "";
	static String HTML_C = "";
	static String HTML_ANCHOR_O = "";
	static String HTML_ANCHOR_C = "";
	static String HTML_ID_O = "";
	static String HTML_ID_C = "";
	static String UNNAME_CHAPTER = "Chapter ";
	static String SIGNAL_CHAPTER_BEGIN = "MKI";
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
	/**
	 * sourceforce direct download link prefix
	 */
	public static String SOURCEFORCE_DIRECT_LINK = "http://master.dl.sourceforge.net/project/gethtmlfromurl/";
	/**
	 * config list host
	 */
	public static String CONFIG_DATASITE = "ghfuConfig.json";
	/**
	 * config user setting
	 */
	public static String CONFIG_USER_SETTING = "userConfig.data";
	/**
	 * app title prefix
	 */
	public static String APP_TITLE = "GetTextFromHtml-V";
	/**
	 * current app version to check update
	 */
	public static String APP_VERSION = "1.4.9";
	/**
	 * temp download folder prefix
	 */
	public static String TMP_PREFIX = "GHFU";
	/**
	 * timeout for request
	 */
	public static int TIME_OUT = 30;
	/**
	 * time sleep between threading
	 */
	public static int SLEEP_TIME = 25;
	/**
	 * user-agent fake as an browser
	 */
	public static String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) coc_coc_browser/61.4.120 Chrome/55.4.2883.120 Safari/537.36";
	/**
	 * link laster version online sourcefore
	 */
	public static String DOWNLOAD_LASTEST_URL = "https://sourceforge.net/projects/gethtmlfromurl/files/latest/download?source=navbar";

	public static void AutoConfigCharsetForDownload() {

	}

	/**
	 * gen html anchor id and title
	 * 
	 * @param anchorID
	 *            - number of anchor
	 * @param title
	 *            - title text for this
	 * @return String title
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getAnchorIDandTitle(int anchorID, String title) {
		return HTML_ANCHOR_O + anchorID + "\">" + title + HTML_ANCHOR_C;
	}

	/**
	 * get current file app.jar
	 * 
	 * @return {@link File}
	 * @author mkbyme Oct 15, 2017
	 */
	public static File getAppJARFile() {
		return new File(System.getProperty("java.class.path"));
	}

	/**
	 * commbine apptitle and appversion
	 * 
	 * @return apptitle with version
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getAppName() {
		return APP_TITLE + APP_VERSION;
	}

	/**
	 * get chapter name with signal before
	 * 
	 * @param id
	 *            - number of signal
	 * @param title
	 *            - chapter title
	 * @return String title contain title and signal
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getChapterNameWithSignal(int id, String title) {
		if (title.trim().isEmpty()) {
			return SIGNAL_CHAPTER_BEGIN + id + " " + UNNAME_CHAPTER + id;
		}
		return SIGNAL_CHAPTER_BEGIN + id + " " + title;
	}

	/**
	 * return link of config.data on sourceforce server
	 * 
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getDownloadLinkConfigFile() {
		return SOURCEFORCE_DIRECT_LINK + CONFIG_DATASITE;
	}

	/**
	 * return auther name in html
	 * 
	 * @param author
	 *            - author name
	 * @return String author in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookAuthorHTML(String author) {
		return HTML_EBOOK_AUTHOR_O + author + HTML_EBOOK_P_C;
	}

	/**
	 * return converter name in html
	 * 
	 * @param converterName
	 *            - converter name
	 * @return String converterName in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookConverterHTML(String converterName) {
		return HTML_EBOOK_CONVERTER_O + converterName + HTML_EBOOK_P_C;
	}

	/**
	 * return creator name in html
	 * 
	 * @param creatorName
	 * @returnString creatorName in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookCreatorHTML(String creatorName) {
		return HTML_EBOOK_CREATOR_O + creatorName + HTML_EBOOK_P_C;
	}

	/**
	 * return info in html
	 * 
	 * @param info
	 * @returnString info in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookDescriptionHTML(String info) {
		return HTML_EBOOK_INTRO_O + info + HTML_EBOOK_P_C;
	}

	/**
	 * return closing ebook info when save in html format
	 * 
	 * @return html closing
	 */
	public static String getEbookInfoClose() {
		return HTML_EBOOK_C;
	}

	/**
	 * return opening file when save in html format
	 * 
	 * @return html opening
	 */
	public static String getEbookInfoOpen() {
		return HTML_EBOOK_O;
	}

	/**
	 * return source in html
	 * 
	 * @param source
	 * @returnString source in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookSourceHTML(String source) {
		return HTML_EBOOK_SOURCE_O + source + HTML_EBOOK_P_C;
	}

	/**
	 * return ebook status in html
	 * 
	 * @param status
	 * @returnString ebook status in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookStatusHTML(String status) {
		return HTML_EBOOK_STATUS_O + status + HTML_EBOOK_P_C;
	}

	/**
	 * return ebook name in html
	 * 
	 * @param storyName
	 * @returnString ebook storyName in html format
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getEbookStoryNameHTML(String storyName) {
		return HTML_EBOOK_STORY_O + storyName + HTML_EBOOK_P_C;
	}

	/**
	 * return closing html file content when save in html format
	 * 
	 * @return html closing
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getHtmlCloseString() {
		return HTML_C;
	}

	/**
	 * return opening html file content with title when save in html format
	 * 
	 * @param title
	 *            - title of html
	 * 
	 * @return opening html
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getHtmlOpenString(String title) {
		return HTML_HEAD_O + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset="
				+ Config.get(EnumConfigKey.ENCODING) + "\" />" + "<title>" + title + " - Created with " + getAppName()
				+ " - Written by Mkbyme" + HTML_HEAD_C + "<style>body{line-height:"
				+ Config.get(EnumConfigKey.LINE_HEIGHT) + "pt;}</style>";
	}

	/**
	 * get id and title
	 * 
	 * @param id
	 *            - number of index
	 * @param title
	 *            - string
	 * @return string
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getIDandTitleString(int id, String title) {
		return HTML_ID_O + id + "\">" + title + HTML_ID_C;
	}

	/**
	 * get current jar path
	 * 
	 * @return jar path
	 * @author mkbyme Oct 15, 2017
	 */
	public static String getJarPath() {
		return Config.class.getProtectionDomain().getCodeSource().getLocation().getHost();
	}

	/**
	 * get number of thread on mutil thread mode
	 * 
	 * @return number
	 * @author mkbyme Oct 15, 2017
	 */
	public static int getNumThread() {
		return (int) Config.get(EnumConfigKey.MAXCONNECTION);
	}

	/**
	 * Before using Method of CommandValue has STRING LOAD FROM FILE Should call
	 * this method 1st
	 * 
	 * @author mkbyme Oct 15, 2017
	 */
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

	/**
	 * update config data file
	 * 
	 * @param timeOut
	 *            - in minisecond
	 * @param sleepTime
	 *            - in minisecond
	 * @author mkbyme Oct 15, 2017
	 */
	public static void updateDownloadConfig(int timeOut, int sleepTime) {
		TIME_OUT = timeOut;
		SLEEP_TIME = sleepTime;
		Config.put(EnumConfigKey.TIME_OUT, TIME_OUT);
		Config.put(EnumConfigKey.SLEEP_TIME, SLEEP_TIME);
		Config.saveConfig(Enumeration.ConfigType.Setting);
	}
}
