package mkgethtml;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import models.PageConfig;
import utils.CommandValue;

public class Config {
	private static HashMap<String, Object> configData = new HashMap<>();
	private static ArrayList<PageConfig> listPageConfig;

	/**
	 * @param pageCode
	 *            - or hostname of fiction website
	 * @return PageConfig of site if have , NULL if not
	 */
	public static PageConfig getByPageCode(String pageCode) {
		PageConfig p = new PageConfig(pageCode);
		if (listPageConfig.contains(p))
			return listPageConfig.get(listPageConfig.indexOf(p));
		return null;
	}

	/**
	 * @param pageCode
	 *            - delete PageConfig when it is wrong.
	 */
	public static void delete(String pageCode) {
		if (listPageConfig.contains(new PageConfig(pageCode))) {
			listPageConfig.remove(new PageConfig(pageCode));

			configData.put("DATASITE", listPageConfig);
			saveConfig();
		}
	}

	public static void add(PageConfig p) {
		listPageConfig.add(p);

		configData.put("DATASITE", listPageConfig);
		saveConfig();
	}

	public static void edit(PageConfig replace,PageConfig replacement) {
		if (listPageConfig.contains(replace)) {
			listPageConfig.set(listPageConfig.indexOf(replace), replacement);

			configData.put("DATASITE", listPageConfig);
			saveConfig();
		}
	}

	/**
	 * Check url is support by app or not
	 * 
	 * @param url
	 * @return 1 if support 0 does not support and -1 using for manual only
	 */
	public static int isSupport(String url) {
		PageConfig check = new PageConfig(url.toLowerCase());
		for (PageConfig pageConfig : listPageConfig) {
			if (check.equals(pageConfig)) {
				if (pageConfig.getIsManualGet())
					return -1;
				return 1;
			}
		}
		return 0;
	}

	/**
	 * get list from xml
	 * 
	 * @return
	 */
	public static ArrayList<PageConfig> getAll() {
		return listPageConfig;
	}

	/**
	 * put value to HashMap Config
	 * 
	 * @param key
	 * @param value
	 */
	public static void put(String key, Object value) {
		configData.put(key, value);
	}

	/**
	 * return Object from key of HashMap Config
	 * 
	 * @param key
	 * @return
	 */
	public static Object get(String key) {
		return getConfig().get(key);
	}

	/**
	 * return key from HashMap Config
	 * 
	 * @param key
	 */
	public static void remove(String key) {
		if (configData != null)
			configData.remove(key);
	}

	public static void saveConfig() {
		File f = new File(CommandValue.configDataPath);
		try {
			if (!f.exists()) {
				f.createNewFile();
			}
			XMLParse.saveConfig(CommandValue.configDataPath, configData);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unchecked")
	private static HashMap<String, Object> getConfig() {
		if (configData.isEmpty()) {
			configData = (HashMap<String, Object>) XMLParse.loadConfig(CommandValue.configDataPath);
			listPageConfig = (ArrayList<PageConfig>) getConfig().get("DATASITE");
		}

		return configData;
	}

	/**
	 * Default methoad need to call before using other methoad
	 * 
	 * @return
	 */
	public static void initConfig() {
		File f = new File(CommandValue.configDataPath);
		if (!f.exists()) {
			createDefaultConfig();
		}

		getConfig();

		CommandValue.initValue();
	}

	static HashMap<String, Object> createDefaultConfig() {
		HashMap<String, Object> config = new HashMap<>();
		File f = new File(CommandValue.configDataPath);

		try {
			f.createNewFile();
			config.put("ENCODING", "UTF-8");
			config.put("LANGUAGE", "vi");
			config.put("MAXCONNECTION", 4);
			config.put("EBOOKCREATOR", "mkbyme");
			config.put("CONVERTER", "");
			config.put("SOURCE", "");
			config.put("AUTHOR", "");
			config.put("EBOOKNAME", "");
			config.put("STATUS", "");
			config.put("INFO", "<br/>Created Tools:<a href =\"https://sourceforge.net/projects/gethtmlfromurl/\"> "
					+ CommandValue.getAppName() + "</a>");

			ArrayList<PageConfig> listPageConfig = new ArrayList<>();

			PageConfig p = new PageConfig();

			p.setPageCode("truyenfull.vn");
			p.setPagingPattern("trang-");
			p.setCssQueryGetListChapter("#list-chapter .row ul");
			p.setCssQueryGetChapterTitle(".row .chapter-title");
			p.setCssQueryGetChapterContent(".row .chapter-c");
			p.setUrlPageTest("http://truyenfull.vn/dai-hoc-la-gi-inspired-by-a-true-story/");
			p.setOverMaxSizePageCountState(MkEnum.OverMaxSizePageCountState.MOVE_TO_LAST);

			listPageConfig.add(p);

			config.put("DATASITE", listPageConfig);

			XMLParse.saveConfig(CommandValue.configDataPath, config);

		} catch (IOException e) {
			e.printStackTrace();
		}
		return config;
	}

}
