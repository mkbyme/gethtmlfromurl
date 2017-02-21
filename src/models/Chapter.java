package models;

public class Chapter {
	private String title;
	private String content;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public Chapter()
	{
		this.title = "";
		this.content = "";
	}
	public Chapter(String title, String content) {
		super();
		this.title = title;
		this.content = content;
	}
}
