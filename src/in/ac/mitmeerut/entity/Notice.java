package in.ac.mitmeerut.entity;

import java.time.LocalDateTime;

public class Notice {
	private int noticeId;
	private String title;
	private String description;
	private NoticeCategory category;
	private LocalDateTime createdAt;
	
	public Notice(int noticeId, String title, String description, NoticeCategory category, LocalDateTime createdAt) {
		super();
		this.noticeId = noticeId;
		this.title = title;
		this.description = description;
		this.category = category;
		this.createdAt = createdAt;
	}
	
	public Notice() {
		// TODO Auto-generated constructor stub
	}

	public int getNoticeId() {
		return noticeId;
	}
	public void setNoticeId(int noticeId) {
		this.noticeId = noticeId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public NoticeCategory getCategory() {
		return category;
	}
	public void setCategory(NoticeCategory category) {
		this.category = category;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Notice [noticeId=" + noticeId + ", title=" + title + ", description=" + description + ", category="
				+ category + ", createdAt=" + createdAt + "]";
	}

	
}
