package models;

import mkgethtml.Enumeration;
import mkgethtml.UrlHandler;

public class PageConfig {

	private String pageCode;
	private String pagingPattern;
	private String cssQueryGetListChapter;
	private String cssQueryGetChapterTitle;
	private String cssQueryGetChapterContent;
	private String urlPageTest;
	private String textGuide;
	private String cssFilter;
	private Boolean isManualGet;
	private Boolean isChapterLinkAsolute;
	private Boolean isEnableChapterSign;
	private Boolean isRevertChapterList = false;
	private Boolean isForumType = false;
	private Enumeration.OverMaxSizePageCountState overMaxSizePageCountState;

	public PageConfig() {
		isManualGet = false;
		isChapterLinkAsolute = true;
		isEnableChapterSign = false;
	}

	public PageConfig(String pageCode) {
		this.pageCode = pageCode;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((pageCode == null) ? 0 : pageCode.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PageConfig other = (PageConfig) obj;
		if (pageCode == null) {
			if (other.pageCode != null)
				return false;
		} else if (!UrlHandler.normalizeHost(pageCode).equals(UrlHandler.normalizeHost(other.pageCode)))
			return false;
		return true;
	}

	@Override
	public String toString() {
		String text = this.pageCode + (isManualGet == true ? " - Type: Manual" : " - Type: Auto");
		return text + (isForumType ? " @Forum" : " @Web");
	}

	public String getPageCode() {
		return pageCode;
	}

	public void setPageCode(String pageCode) {
		this.pageCode = pageCode;
	}

	public String getPagingPattern() {
		return pagingPattern;
	}

	public void setPagingPattern(String pagingPattern) {
		this.pagingPattern = pagingPattern;
	}

	public String getCssQueryGetListChapter() {
		return cssQueryGetListChapter;
	}

	public void setCssQueryGetListChapter(String cssQueryGetListChapterContaint) {
		this.cssQueryGetListChapter = cssQueryGetListChapterContaint;
	}

	public String getCssQueryGetChapterTitle() {
		return cssQueryGetChapterTitle;
	}

	public void setCssQueryGetChapterTitle(String cssQueryGetChapterTitle) {
		this.cssQueryGetChapterTitle = cssQueryGetChapterTitle;
	}

	public String getCssQueryGetChapterContent() {
		return cssQueryGetChapterContent;
	}

	public void setCssQueryGetChapterContent(String cssQueryGetChapterContent) {
		this.cssQueryGetChapterContent = cssQueryGetChapterContent;
	}

	public String getUrlPageTest() {
		return urlPageTest;
	}

	public void setUrlPageTest(String urlPageTest) {
		this.urlPageTest = urlPageTest;
	}

	public String getTextGuide() {
		return textGuide;
	}

	public void setTextGuide(String textGuide) {
		this.textGuide = textGuide;
	}

	public String getCssFilter() {
		return cssFilter;
	}

	public void setCssFilter(String cssRemoveContent) {
		this.cssFilter = cssRemoveContent;
	}

	public Boolean getIsManualGet() {
		return isManualGet;
	}

	public void setIsManualGet(Boolean isManualGet) {
		this.isManualGet = isManualGet;
	}

	public Boolean getIsChapterLinkAsolute() {
		return isChapterLinkAsolute;
	}

	public void setIsChapterLinkAsolute(Boolean isChapterLinkAsolute) {
		this.isChapterLinkAsolute = isChapterLinkAsolute;
	}

	public Enumeration.OverMaxSizePageCountState getOverMaxSizePageCountState() {
		return overMaxSizePageCountState;
	}

	public void setOverMaxSizePageCountState(Enumeration.OverMaxSizePageCountState overMaxSizePageCountState) {
		this.overMaxSizePageCountState = overMaxSizePageCountState;
	}

	public Boolean getIsEnableChapterSign() {
		return isEnableChapterSign;
	}

	public void setIsEnableChapterSign(Boolean isEnableChapterSign) {
		this.isEnableChapterSign = isEnableChapterSign;
	}

	public Boolean getIsRevertChapterList() {
		return isRevertChapterList;
	}

	public void setIsRevertChapterList(Boolean isRevertChapterList) {
		this.isRevertChapterList = isRevertChapterList;
	}

	public Boolean getIsForumType() {
		return isForumType;
	}

	public void setIsForumType(Boolean isForumType) {
		this.isForumType = isForumType;
	}

}
