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
public class MkEnum {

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
