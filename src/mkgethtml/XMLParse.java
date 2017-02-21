package mkgethtml;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class XMLParse {


	@SuppressWarnings("resource")
	public static Object loadConfig(String filePath) {
		Object o = null;
		try {
			o = (Object) new XMLDecoder(new BufferedInputStream(new FileInputStream(filePath))).readObject();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return o;
	}

	public static void saveConfig(String filePath, Object object) {
		try {
			XMLEncoder encoder;
			encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(filePath)));
			encoder.writeObject(object);
			encoder.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

}
