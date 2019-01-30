/**
 * 
 */
package utils;

import java.text.DateFormat;
import java.util.Date;

import main.JExceptionDialog;

/**
 * @author nxcuo
 *
 */
public class CommonExceptionHandle {
	
	/**
	 * flag, check that has exception was show on.
	 */
	public static Boolean IsHasException = false;

	public static void HandleException(Exception ex, String desciption) {
		
		CommonExceptionHandle.IsHasException = true;
		DateFormat df = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT);
		StringBuilder sb = new StringBuilder();
		sb.append("OCCUR: " + desciption + "\n");
		sb.append("TIME: " + df.format(new Date()) + "\n");
		sb.append("CONTENT: " + ex + "\n");
		sb.append("STACKTRACE:\n");
		for (StackTraceElement line : ex.getStackTrace()) {
			sb.append(line.toString() + "\n");
		}

		new JExceptionDialog(sb.toString()).setVisible(true);
	}
}
