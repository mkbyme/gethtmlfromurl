package utils;

import java.awt.HeadlessException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JLabel;

import mkgethtml.Config;
import mkgethtml.Enumeration.EnumConfigKey;
import resource.text.Messages;

public class CheckUpdate {
	public static void deleteOldVersion() {
		Object lastVersionJarPathO = Config.get(EnumConfigKey.DELETE_ON_EXIST);
		if (lastVersionJarPathO != null) {
			String lastVersionJarPath = lastVersionJarPathO.toString();
			try {
				Files.deleteIfExists(Paths.get(lastVersionJarPath));
				Config.remove(EnumConfigKey.DELETE_ON_EXIST);
				Config.saveConfig();

			} catch (Exception e) {
				try {

					Thread.sleep(1000);
					Files.deleteIfExists(Paths.get(lastVersionJarPath));
					Config.remove(EnumConfigKey.DELETE_ON_EXIST);
					Config.saveConfig();
				} catch (InterruptedException | IOException e2) {
					e2.printStackTrace();
				}
				e.printStackTrace();
			}

		}
	}

	String fileToDownload = "";
	public String jarName = "";
	public String fileSize = "";
	public String message = "";
	public Date date;
	public Boolean isAppUpdated = false;

	public Boolean isConfigUpdated = false;

	Boolean checkNetworking() {
		HttpURLConnection conn;
		try {
			conn = (HttpURLConnection) new URL("http://google.com").openConnection();
			conn.setConnectTimeout(3000);
			conn.connect();
			conn.disconnect();
			return true;
		} catch (IOException e) {
			return false;
		}

	}

	void deleteOnStart() throws IOException {
		Config.put(mkgethtml.Enumeration.EnumConfigKey.DELETE_ON_EXIST, CommonValue.getAppJARFile().getName());
		Config.saveConfig();

		java.awt.Desktop.getDesktop().open(new File(jarName));
		System.exit(0);
	}

	public Boolean isAppUpdate() {
		String updateString = GetFileUtil.getStringContentFromURI(CommonValue.sourceForceDirectLink + "UPDATE.txt");
		String updates[] = updateString.split(";");
		updates[2] = updates[2].replace("\r\n", "");

		// setup value for download and show
		jarName = "GetTextFromHtml-V" + updates[0] + ".jar";

		fileSize = updates[2];
		try {
			date = new SimpleDateFormat("yyyy/MM/dd").parse(updates[1]);
		} catch (ParseException e) {
			CommonExceptionHandle.HandleException(e, Messages.getGlobalString("error.convertDatetimeError"));
		}

		fileToDownload = CommonValue.sourceForceDirectLink + jarName;

		String[] newVersion = updates[0].split("\\.");
		String[] currentVersion = CommonValue.appVersion.split("\\.");

		// compare Version
		int current, newVer;
		int tc = 0, tn = 0;
		for (int i = 0; i < currentVersion.length; i++) {
			current = Integer.parseInt(currentVersion[i]);
			newVer = Integer.parseInt(newVersion[i]);
			if (i == 0) {
				tc += current * 10000;
				tn += newVer * 10000;
			} else if (i == 1) {
				tc += current * 1000;
				tn += newVer * 1000;
			} else {
				if (newVer > 10 && current > 10) {
					tn += newVer;
					tc += current;
				} else if (newVer > 10) {
					tn += newVer;
					tc += current * 10;
				} else if (current > 10) {
					tn += newVer * 10;
					tc += current;
				} else {
					tn += newVer;
					tc += current;
				}

			}

		}
		if (tn > tc) {
			message = GetFileUtil.getStringContentFromURI(CommonValue.sourceForceDirectLink + "NEWS.txt");
			return false;
		}

		return true;
	}

	public Boolean isConfigFileUpdate() {
		try {
			File currentConfigFile = new File(CommonValue.configDataPath);
			URL url = new URL(CommonValue.getDownloadLinkConfigFile());
			long onlineLength = url.openConnection().getContentLengthLong();
			if (currentConfigFile.length() < onlineLength) {
				// setup value for download and show
				jarName = CommonValue.getAppJARFile().getName();
				fileToDownload = CommonValue.sourceForceDirectLink + CommonValue.configDataPath;
				fileSize = (onlineLength / 1024) + " Kbs";
				message = GetFileUtil.getStringContentFromURI(CommonValue.sourceForceDirectLink + "NEWSHOST.txt");

				return false;
			}
		} catch (

		IOException e) {
			e.printStackTrace();
			CommonExceptionHandle.HandleException(e, Messages.getGlobalString("error.occurWhenCheckingUpdateConfig"));
		}
		return true;
	}

	/**
	 * Check update for application and config file.
	 * 
	 * @return true - all are update * @throws IOException
	 */
	public Boolean isUpdated() throws IOException {
		Boolean bValue = checkNetworking();
		// if not has network skip
		if (!bValue) {
			bValue = true;
			isAppUpdated = isConfigUpdated = true;
		}
		// check network connection is working
		else if (bValue) {
			// check app first
			isAppUpdated = isAppUpdate();
			// if app is update to date -> check config
			if (isAppUpdated) {
				isConfigUpdated = isConfigFileUpdate();
			}

			bValue = isAppUpdated & isConfigUpdated;
		}
		return bValue;

	}

	public void setFileDownloadLink(String link) {
		fileToDownload = link;
	}

	public void updateApp(JLabel lblStatus) {
		Thread t = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					lblStatus.setText(Messages.getGlobalString("lblStatus.startingUpdate"));
					// jar file
					URL u = new URL(fileToDownload);

					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.dowloadingUpdate"), jarName, fileSize));
					ReadableByteChannel rbc = Channels.newChannel(u.openStream());
					FileOutputStream fos = new FileOutputStream(jarName);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);

					fos.close();

					lblStatus.setText(String.format(Messages.getGlobalString("lblStatus.downloadUpdateCompleted"),
							fileToDownload));

					// config file
					lblStatus.setText(Messages.getGlobalString("lblStatus.downloadConfigFile"));
					u = new URL(CommonValue.sourceForceDirectLink + "ghfuConfig.data");
					rbc = Channels.newChannel(u.openStream());
					fos = new FileOutputStream(CommonValue.configDataPath);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);

					fos.close();

					lblStatus.setText(Messages.getGlobalString("lblStatus.downloadConfigFileCompleted"));
					// complete
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 3));
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 2));
					Thread.sleep(1000);
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 1));
					Thread.sleep(1000);

					// delete current file at start and exit
					deleteOnStart();

				} catch (HeadlessException | IOException | InterruptedException e) {
					e.printStackTrace();
					CommonExceptionHandle.HandleException(e, Messages.getGlobalString("error.updateError"));
				}
			}
		});
		t.start();

	}

	public void updateConfig(final JLabel lblStatus) throws IOException {
		Thread t = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					lblStatus.setText(Messages.getGlobalString("lblStatus.startingUpdate"));

					URL u = new URL(CommonValue.sourceForceDirectLink + "ghfuConfig.data");
					lblStatus.setText(Messages.getGlobalString("lblStatus.downloadConfigFile"));
					ReadableByteChannel rbc = Channels.newChannel(u.openStream());
					FileOutputStream fos = new FileOutputStream(CommonValue.configDataPath);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
					fos.close();
					lblStatus.setText(Messages.getGlobalString("lblStatus.downloadConfigFileCompleted"));
					// complete
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 3));
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 2));
					Thread.sleep(1000);
					lblStatus.setText(
							String.format(Messages.getGlobalString("lblStatus.updateCompleteRestartAfterSecs"), 1));
					Thread.sleep(1000);
					// restart app
					java.awt.Desktop.getDesktop().open(CommonValue.getAppJARFile());

					System.exit(0);

				} catch (IOException | InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t.start();
	}

}
