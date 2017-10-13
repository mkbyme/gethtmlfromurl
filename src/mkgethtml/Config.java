package mkgethtml;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.SwingUtilities;

import javafx.application.Platform;
import mkgethtml.Enumeration.EnumConfigKey;
import models.PageConfig;
import utils.CommonValue;

public class Config {
	private static HashMap<Enumeration.EnumConfigKey, Object> configData = new HashMap<>();
	private static ArrayList<PageConfig> listPageConfig;

	public static void add(PageConfig p) {
		listPageConfig.add(p);

		configData.put(EnumConfigKey.DATASITE, listPageConfig);
		saveConfig();
	}

	static HashMap<Enumeration.EnumConfigKey, Object> createDefaultConfig() {
		HashMap<Enumeration.EnumConfigKey, Object> config = new HashMap<>();
		File f = new File(CommonValue.configDataPath);

		try {
			f.createNewFile();
			// config.put("ENCODING", "UTF-8");
			config.put(EnumConfigKey.LANGUAGE, "vi");
			config.put(EnumConfigKey.MAXCONNECTION, 4);
			config.put(EnumConfigKey.EBOOKCREATOR, "mkbyme");
			config.put(EnumConfigKey.CONVERTER, "");
			config.put(EnumConfigKey.SOURCE, "");
			config.put(EnumConfigKey.AUTHOR, "");
			config.put(EnumConfigKey.EBOOKNAME, "");
			config.put(EnumConfigKey.STATUS, "");
			config.put(EnumConfigKey.INFO,
					"<br/>Created Tools:<a href =\"https://sourceforge.net/projects/gethtmlfromurl/\"> "
							+ CommonValue.getAppName() + "</a>");
			config.put(EnumConfigKey.ENCODING, "UTF-8");

			ArrayList<PageConfig> listPageConfig = new ArrayList<>();

			PageConfig p = new PageConfig();

			p.setPageCode("truyenfull.vn");
			p.setPagingPattern("trang-");
			p.setCssQueryGetListChapter("#list-chapter .row ul{start=0&end=n}");
			p.setCssQueryGetChapterTitle(".row .chapter-title");
			p.setCssQueryGetChapterContent(".row .chapter-c");
			p.setUrlPageTest("http://truyenfull.vn/dai-hoc-la-gi-inspired-by-a-true-story/");
			p.setOverMaxSizePageCountState(Enumeration.OverMaxSizePageCountState.MOVE_TO_LAST);

			listPageConfig.add(p);

			config.put(EnumConfigKey.DATASITE, listPageConfig);

			XMLParse.saveConfig(CommonValue.configDataPath, config);

		} catch (IOException e) {
			e.printStackTrace();
		}
		return config;
	}

	/**
	 * @param pageCode
	 *            - delete PageConfig when it is wrong.
	 */
	public static void delete(String pageCode) {
		if (listPageConfig.contains(new PageConfig(pageCode))) {
			listPageConfig.remove(new PageConfig(pageCode));

			configData.put(EnumConfigKey.DATASITE, listPageConfig);
			saveConfig();
		}
	}

	public static void edit(PageConfig replace, PageConfig replacement) {
		if (listPageConfig.contains(replace)) {
			listPageConfig.set(listPageConfig.indexOf(replace), replacement);

			configData.put(EnumConfigKey.DATASITE, listPageConfig);
			saveConfig();
		}
	}

	/**
	 * return Object from key of HashMap Config
	 * 
	 * @param key
	 * @return
	 */
	public static Object get(Enumeration.EnumConfigKey key) {
		return getConfig().get(key);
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
	 * @param pageCode
	 *            - or hostname of fiction website
	 * @return PageConfig of site if have , NULL if not
	 */
	public static PageConfig getByPageCode(String pageCode) {
		PageConfig p = new PageConfig(pageCode);
		if (listPageConfig.contains(p)) {
			return listPageConfig.get(listPageConfig.indexOf(p));
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static HashMap<Enumeration.EnumConfigKey, Object> getConfig() {
		if (configData.isEmpty()) {
			try {
				configData = (HashMap<Enumeration.EnumConfigKey, Object>) XMLParse
						.loadConfig(CommonValue.configDataPath);
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			listPageConfig = (ArrayList<PageConfig>) getConfig().get(EnumConfigKey.DATASITE);

		}

		return configData;
	}

	/**
	 * Default methoad need to call before using other methoad
	 * 
	 * @return
	 */
	public static void initConfig() {
		File f = new File(CommonValue.configDataPath);
		if (!f.exists()) {
			createDefaultConfig();
		}

		getConfig();

		CommonValue.initValue();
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
				if (pageConfig.getIsManualGet()) {
					return -1;
				}
				return 1;
			}
		}
		return 0;
	}

	/**
	 * put value to HashMap Config
	 * 
	 * @param key
	 * @param value
	 */
	public static void put(Enumeration.EnumConfigKey key, Object value) {
		if (Platform.isFxApplicationThread()) {
			SwingUtilities.invokeLater(new Runnable() {

				@Override
				public void run() {
					configData.put(key, value);
				}
			});
		} else {
			configData.put(key, value);
		}
	}

	/**
	 * put value to HashMap Config
	 * 
	 * @param key
	 * @param value
	 * @param isSave
	 *            - save after put value
	 */
	public static void put(Enumeration.EnumConfigKey key, Object value, Boolean isSave) {
		if (Platform.isFxApplicationThread()) {
			SwingUtilities.invokeLater(new Runnable() {

				@Override
				public void run() {
					configData.put(key, value);
					if (isSave) {
						saveConfig();
					}
				}
			});
		} else {
			configData.put(key, value);
			if (isSave) {
				saveConfig();
			}
		}
	}

	/**
	 * Recreate file Config struc if could not be loaded
	 */
	public static void reConfig() {
		createDefaultConfig();
		configData.clear();
		getConfig();

	}

	/**
	 * return key from HashMap Config
	 * 
	 * @param key
	 */
	public static void remove(Enumeration.EnumConfigKey key) {
		if (configData != null) {
			configData.remove(key);
		}
	}

	public static void saveConfig() {
		File f = new File(CommonValue.configDataPath);
		try {
			if (!f.exists()) {
				f.createNewFile();
			}
			XMLParse.saveConfig(CommonValue.configDataPath, configData);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
