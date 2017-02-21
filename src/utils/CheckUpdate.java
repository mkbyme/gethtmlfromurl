package utils;

import java.awt.HeadlessException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import javax.swing.JLabel;

import org.json.JSONException;
import org.json.JSONObject;

import mkgethtml.Config;

public class CheckUpdate {
	String fileToDownload = "";

	public String jarName = "";
	public String fileSize = "";
	public String message = "";
	public Date date;
	public Boolean isAppUpdated = false;
	public Boolean isConfigUpdated = false;

	/**
	 * Check update for application and config file.
	 * 
	 * @return true - all are update * @throws IOException
	 */
	public Boolean isUpdated() throws IOException {
		// check app first
		isAppUpdated = isAppUpdate();
		// if app is update to date -> check config
		if (isAppUpdated)
			isConfigUpdated = isConfigFileUpdate();

		return isAppUpdated & isConfigUpdated;
	}

	public Boolean isAppUpdate() {
		String releaseStr = getStringContentFromURI(CommandValue.releaseJSONLink);
		// parse JSON, check app update
		try {
			JSONObject jsonO = new JSONObject(releaseStr).getJSONObject("release");

			// setup value for download and show
			jarName = jsonO.getString("filename").substring(1);
			long fileSizeLong = jsonO.getLong("bytes");
			fileSize = (fileSizeLong / 1024) + " Kbs";
			date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(jsonO.getString("date"));
			fileToDownload = CommandValue.sourceForceDirectLink + jarName;

			String[] newVersion = jarName.replaceAll("[^\\.\\d]", "").split("\\.");
			String[] currentVersion = CommandValue.appVersion.split("\\.");

			// compare Version
			int current, newVer;
			int tc = 0, tn = 0;
			for (int i = 0; i < currentVersion.length; i++) {
				current = Integer.parseInt(currentVersion[i]);
				newVer = Integer.parseInt(newVersion[i]);
				if (i == 0) {
					tc += current * 100;
					tn += newVer * 100;
				} else if (i == 1) {
					tc += current * 10;
					tn += newVer * 10;
				} else {

					if (newVer < 10) {
						tn += newVer;
						tc += current;
					} else {
						tn += newVer;
						if (current < 10)
							tc += current * 10;
						else
							tc += current;
					}
				}
			}
			if (tn > tc) {
				message = getStringContentFromURI(CommandValue.sourceForceDirectLink + "NEWS.txt");
				return false;
			}

		} catch (JSONException | ParseException e) {
			e.printStackTrace();
		}

		return true;
	}

	public Boolean isConfigFileUpdate() {
		try {
			File currentConfigFile = new File(CommandValue.configDataPath);
			URL url = new URL(CommandValue.getDownloadLinkConfigFile());
			long onlineLength = url.openConnection().getContentLengthLong();
			if (currentConfigFile.length() < onlineLength) {
				// setup value for download and show
				jarName = CommandValue.getAppJARFile().getName();
				fileToDownload = CommandValue.sourceForceDirectLink + CommandValue.configDataPath;
				fileSize = (onlineLength / 1024) + " Kbs";
				message = getStringContentFromURI(CommandValue.sourceForceDirectLink + "NEWSHOST.txt");

				return false;
			}
		} catch (

		IOException e) {
			e.printStackTrace();
		}
		return true;
	}

	private String getStringContentFromURI(String url) {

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
		String arr[] = back.split("\n\r",3);
		if (arr.length == 3)
			return arr[2];
		return back;
	}

	public void updateApp(JLabel lblStatus) {
		Thread t = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					lblStatus.setText("Starting update...");
					// jar file
					URL u = new URL(fileToDownload);

					lblStatus.setText("Downloading: " + jarName + ", Size: " + fileSize);
					ReadableByteChannel rbc = Channels.newChannel(u.openStream());
					FileOutputStream fos = new FileOutputStream(jarName);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);

					fos.close();

					lblStatus.setText("Download " + fileToDownload + " commplete");

					// config file
					lblStatus.setText("Downloading config file: ghfuConfig.data");
					u = new URL(CommandValue.sourceForceDirectLink + "ghfuConfig.data");
					rbc = Channels.newChannel(u.openStream());
					fos = new FileOutputStream(CommandValue.configDataPath);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);

					fos.close();

					lblStatus.setText("Downloading config file ghfuConfig.data complete");
					// complete
					lblStatus.setText("Hoàn tất cập nhật, Khởi động lại phần mềm sau 3s");
					lblStatus.setText("Khởi động lại phần mềm trong 2s");
					Thread.sleep(1000);
					lblStatus.setText("Khởi động lại phần mềm trong 1s");
					Thread.sleep(1000);

					// delete current file at start and exit
					deleteOnStart();

				} catch (HeadlessException | IOException | InterruptedException e) {
					e.printStackTrace();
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
					lblStatus.setText("Starting update config...");

					URL u = new URL(CommandValue.sourceForceDirectLink + "ghfuConfig.data");
					lblStatus.setText("Downloading config file: ghfuConfig.data");
					ReadableByteChannel rbc = Channels.newChannel(u.openStream());
					FileOutputStream fos = new FileOutputStream(CommandValue.configDataPath);
					fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
					fos.close();
					lblStatus.setText("Downloading config file ghfuConfig.data complete");
					// complete
					lblStatus.setText("Hoàn tất cập nhật, Khởi động lại phần mềm sau 3s");
					lblStatus.setText("Khởi động lại phần mềm trong 2s");
					Thread.sleep(1000);
					lblStatus.setText("Khởi động lại phần mềm trong 1s");
					Thread.sleep(1000);

					// restart app
					// java.awt.Desktop.getDesktop().open(new File(jarName));
					java.awt.Desktop.getDesktop().open(CommandValue.getAppJARFile());

					System.exit(0);

				} catch (IOException | InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t.start();
	}

	void deleteOnStart() throws IOException {
		Config.put("DELETE_ON_EXIST", CommandValue.getAppJARFile().getName());
		Config.saveConfig();

		java.awt.Desktop.getDesktop().open(new File(jarName));
		System.exit(0);
	}

	public static void deleteOldVersion() {
		Object lastVersionJarPathO = Config.get("DELETE_ON_EXIST");
		if (lastVersionJarPathO != null) {
			String lastVersionJarPath = lastVersionJarPathO.toString();
			try {
				Files.deleteIfExists(Paths.get(lastVersionJarPath));
				Config.remove("DELETE_ON_EXIST");
				Config.saveConfig();
			} catch (Exception e) {
				try {
					Thread.sleep(3000);
					Files.deleteIfExists(Paths.get(lastVersionJarPath));
					Config.remove("DELETE_ON_EXIST");
					Config.saveConfig();
				} catch (InterruptedException | IOException e2) {
					e2.printStackTrace();
				}
				e.printStackTrace();
			}

		}
	}

	public void setFileDownloadLink(String link) {
		fileToDownload = link;
	}
}
