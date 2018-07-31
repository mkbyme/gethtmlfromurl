package mkgethtml;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import mkgethtml.Enumeration.ConfigType;
import mkgethtml.Enumeration.EnumConfigKey;
import models.PageConfig;
import utils.CommonValue;
import utils.JSONUtil;
import utils.XMLParse;

/**
 * host manager
 * 
 * @author nxcuo
 *
 */
public class HostConfig {
	private static ArrayList<PageConfig> configHost;

	/**
	 * add new host
	 * 
	 * @param p
	 */
	public static void addHost(PageConfig p) {
		configHost.add(p);
		saveConfig(ConfigType.DataSite);
	}

	/**
	 * delete host by pageCode
	 * 
	 * @param pageCode
	 */
	public static void deleteHostByPageCode(String pageCode) {
		if (configHost.contains(new PageConfig(pageCode))) {
			configHost.remove(new PageConfig(pageCode));
			saveConfig(ConfigType.DataSite);
		}
	}

	/**
	 * edit host
	 * 
	 * @param replace
	 * @param replacement
	 */
	public static void editHost(PageConfig replace, PageConfig replacement) {
		if (configHost.contains(replace)) {
			configHost.set(configHost.indexOf(replace), replacement);
			saveConfig(ConfigType.DataSite);
		}
	}

	/**
	 * init default config for user and hostconfig
	 * 
	 * @param isReconfig
	 *            - force create
	 */
	static void createDefaultConfig(Boolean isReconfig) {
		createDefaultHostConfig(isReconfig);
		createDefaultUserConfig(isReconfig);
	}

	/**
	 * create user default config
	 * 
	 * @param isReconfig
	 *            - force create
	 */
	static void createDefaultUserConfig(Boolean isReconfig) {
		HashMap<Enumeration.EnumConfigKey, Object> config = new HashMap<>();
		String configPath = getConfigPathByConfigType(ConfigType.Setting);

		try {
			File file = new File(configPath);

			config.put(EnumConfigKey.LANGUAGE, "vi");
			config.put(EnumConfigKey.RECENT_FOLDER, "D:");
			config.put(EnumConfigKey.LINE_HEIGHT, 16);
			config.put(EnumConfigKey.SLEEP_TIME, 30);
			config.put(EnumConfigKey.TIME_OUT, 60);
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

			Boolean isSave = false;
			if (!file.exists()) {
				file.createNewFile();
				isSave = true;

			} else if (isReconfig) {
				isSave = true;
			}
			if (isSave) {
				XMLParse.saveConfig(configPath, config);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * default list host config
	 * 
	 * @param isReconfig
	 *            - force create
	 */
	static void createDefaultHostConfig(Boolean isReconfig) {
		String configPath = getConfigPathByConfigType(ConfigType.DataSite);
		try {
			File file = new File(configPath);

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

			Boolean isSave = false;
			if (!file.exists()) {
				file.createNewFile();
				isSave = true;

			} else if (isReconfig) {
				isSave = true;
			}
			if (isSave) {
				try {
					JSONUtil.saveConfig(configPath, listPageConfig);
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * get list from json
	 * 
	 * @return
	 */
	public static ArrayList<PageConfig> getAllHostConfig() {
		return configHost;
	}

	/**
	 * @param pageCode
	 *            - or hostname of fiction website
	 * @return PageConfig of site if have , NULL if not
	 */
	public static PageConfig getHostConfigByPageCode(String pageCode) {
		PageConfig p = new PageConfig(pageCode);
		if (configHost.contains(p)) {
			return configHost.get(configHost.indexOf(p));
		}
		return null;
	}

	/**
	 * load config
	 */
	private static void loadConfig() {
		// load list host
		if (configHost.isEmpty()) {
			try {

				configHost = JSONUtil.loadConfig(getConfigPathByConfigType(ConfigType.DataSite));
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}

	}

	/**
	 * Default method need to call before using other methoad
	 * 
	 * @return
	 */
	public static void initConfig() {

		createDefaultConfig(false);

		loadConfig();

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
		for (PageConfig pageConfig : configHost) {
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
	 * Recreate file Config struct if could not be loaded
	 */
	public static void reConfig() {
		createDefaultConfig(true);

		loadConfig();

	}

	/**
	 * Save config by config Type
	 * 
	 * @param configType
	 */
	public static void saveConfig(Enumeration.ConfigType configType) {
		String configPath = getConfigPathByConfigType(configType);
		File f = new File(configPath);

		try {
			if (!f.exists()) {
				f.createNewFile();
			}
			switch (configType) {
			case DataSite:
				JSONUtil.saveConfig(configPath, configHost);

				break;
			case Setting:

			default:
				JSONUtil.saveConfig(configPath, configHost);
				break;
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * get config path by configType
	 * 
	 * @param configType
	 * @return String
	 * 
	 */
	private static String getConfigPathByConfigType(Enumeration.ConfigType configType) {
		String ret = "";
		switch (configType) {
		case DataSite:
			ret = CommonValue.CONFIG_DATASITE;
			break;
		case Setting:
			ret = CommonValue.CONFIG_USER_SETTING;
			break;

		default:
			ret = CommonValue.CONFIG_DATASITE;
			break;
		}
		return ret;
	}
}
