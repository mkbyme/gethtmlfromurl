package main;

import java.awt.EventQueue;
import java.io.File;
import java.io.IOException;
import java.util.TimerTask;

import mkgethtml.Config;
import utils.CheckUpdate;
import utils.CommandValue;

public class Main {
	public static UI window;
	public static PageConfigManager pageConfigManager;
	public static Setting setting;

	public static void main(String args[]) throws Exception {

		Config.initConfig();
		// change cert
		File f = new File("jssecacerts");
		if (f.exists()) {
			System.setProperty("javax.net.ssl.trustStore", "jssecacerts");
		}

		System.setProperty("file.encoding", "UTF-8");
		if (args.length == 0)
			EventQueue.invokeLater(new Runnable() {
				public void run() {
					try {
						// splash screen
						java.util.Timer timer = new java.util.Timer("Loading");
						timer.schedule(new TimerTask() {
							@Override
							public void run() {
								try {
									window = new UI();

									SplashScreen ss = new SplashScreen();
									ss.setVisible(true);

									pageConfigManager = new PageConfigManager();
									setting = new Setting();
									// delete on exist of CheckUpdate;
									CheckUpdate.deleteOldVersion();

									ss.setStatus("Kiểm tra cập nhật...");
									// check and not show frameUpdate
									CheckUpdate c = window.checkUpdate(true);
									Update frameUpdate = null;
									// if has update show update dialog
									if (!c.isAppUpdated || !c.isConfigUpdated) {
										if (!c.isAppUpdated) {

											ss.setStatus("Có phiên bản mới, version: "
													+ c.jarName.replaceAll("[^\\.\\d]", ""));
											Thread.sleep(1000);
											ss.setVisible(false);

											frameUpdate = new Update(
													"Cập nhật phần mềm - Hiện tại: " + CommandValue.appVersion
															+ ", Mới nhất: " + c.jarName.replaceAll("[^\\.\\d]", ""),
													c.message, "Cập Nhật", "Bỏ Qua", c);

										} else if (!c.isConfigUpdated) {
											ss.setStatus(
													"Có phiên thiết lập mới: " + c.message.substring(0, 20) + "...");
											Thread.sleep(1000);
											ss.setVisible(false);

											frameUpdate = new Update("Cập nhật file dữ liệu[Cập nhật file mới]",
													c.message, "Cập Nhật", "Bỏ Qua", c);
										}
										frameUpdate.frmUpdate.setVisible(true);
									} // else show UI frame
									else {
										Thread.sleep(100);
										ss.setStatus("Tất cả đã được cập nhật!");
										ss.setVisible(false);
										Thread.sleep(100);

										window.jfrmUiGetHtml.setVisible(true);
									}

								} catch (IOException | InterruptedException e) {
									e.printStackTrace();
								}
							}
						}, 100);

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
		else {
			// turn off laucher
			if (args[0].toLowerCase().equals("launcher")) {
				if (args[1].toLowerCase().equals("off")) {
					window = new UI();

					pageConfigManager = new PageConfigManager();
					setting = new Setting();

					window.jfrmUiGetHtml.setVisible(true);
				}
			}
		}
	}
}
