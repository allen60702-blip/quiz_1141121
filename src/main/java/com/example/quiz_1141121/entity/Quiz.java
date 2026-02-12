package com.example.quiz_1141121.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "quiz")
public class Quiz {
	
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	@Column(name = "id")
	private int id;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@Column(name = "end_date")
	private LocalDate endDate;
	
	/* 這邊如果命名為 isPublished 在生成getter的時候
	 * 他其實會生成為 isPublished 的名稱，但是照理說應該為 isIsPublished，他的 is 被吃掉了
	 * 這在串接資料庫 要 mapping 時，會有問題，因為它會呈現為預設值 false
	 * 所以如果是跟資料庫有關的 布林屬性 就把習慣命名方式的 is 拿掉。 */
	@Column(name = "is_published")
	private boolean published;

	public Quiz() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Quiz(String title, String description, LocalDate startDate, LocalDate endDate, boolean published) {
		super();
		this.title = title;
		this.description = description;
		this.startDate = startDate;
		this.endDate = endDate;
		this.published = published;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}
	
	

}
