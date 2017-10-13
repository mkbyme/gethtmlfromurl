/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mkgethtml;

/**
 *
 * @author Adminz
 */
public class Enumeration {

	/**
	 * @author nxcuo Enum get Config Key
	 */
	public enum EnumConfigKey {
		/// Language of app
		LANGUAGE,
		/// Line height
		LINE_HEIGHT,
		/// store all page config
		DATASITE,
		/// Ebook Info - Name
		EBOOKNAME,
		/// Ebook Info - Author
		AUTHOR,
		/// Ebook Info - Creator
		EBOOKCREATOR,
		/// Ebook Info - Info
		INFO,
		/// Ebook Info - Source
		SOURCE,
		/// Ebook Info - Status of ebook
		STATUS,
		/// Ebook Info - Converter's Name
		CONVERTER,
		/// Max connection to download
		MAXCONNECTION,
		/// Last folder
		RECENT_FOLDER,
		/// time to sleep between thread download
		SLEEP_TIME,
		/// time out to download
		TIME_OUT,
		/// after update will delete this file
		DELETE_ON_EXIST,
		/// app encoding
		ENCODING,
		/// truyencv userid to unblock
		TRUYENCVUSERID,
		///browser loading image
		ISLOADIMAGE,

	}

	public enum OverMaxSizePageCountState {
		MOVE_TO_FIRST(1), MOVE_TO_LAST(2), MOVE_TO_PAGE_WITHOUT_CHAPTER_LIST(3);

		private int value;

		OverMaxSizePageCountState(int value) {
			this.value = value;
		}

		public int getInt() {
			return value;

		}

	}
}
