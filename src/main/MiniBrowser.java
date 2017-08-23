package main;

import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import utils.CommonValue;

public class MiniBrowser extends Application {
	private static final String BLANK_IMAGE_LOC = "https://upload.wikimedia.org/wikipedia/commons/c/ce/Transparent.gif";
	public static final String WEBSITE_LOC = "http://truyencv.com/vo-dich-kiem-vuc/chuong-10/";
	public static final String IMAGE_MIME_TYPE_PREFIX = "image/";

	public static void main(String[] args) throws IOException {
		URL.setURLStreamHandlerFactory(new URLStreamHandlerFactory() {
			@Override
			public URLStreamHandler createURLStreamHandler(String protocol) {
				if ("http".equals(protocol)) {
					return new sun.net.www.protocol.http.Handler() {
						@Override
						protected URLConnection openConnection(URL url, Proxy proxy) throws IOException {
							String[] fileParts = url.getFile().split("\\?");
							String contentType = URLConnection.guessContentTypeFromName(fileParts[0]);
							
							if (fileParts[0].endsWith(".svg")) {
								contentType = "image/svg";
							}
							System.out.println(url.getFile() + " : " + contentType);
							if ((contentType != null && contentType.startsWith(IMAGE_MIME_TYPE_PREFIX))) {
								return new URL(BLANK_IMAGE_LOC).openConnection();
							} else {
								return super.openConnection(url, proxy);
							}
						}
					};
				}

				return null;
			}
		});

		Application.launch();
	}

	@Override
	public void start(Stage stage) throws Exception {
		WebView webView = new WebView();
		WebEngine engine = webView.getEngine();
		engine.load(WEBSITE_LOC);
		engine.setJavaScriptEnabled(true);
		engine.setUserAgent(CommonValue.USER_AGENT);
		stage.setScene(new Scene(new StackPane(webView)));
		stage.show();
	}
}