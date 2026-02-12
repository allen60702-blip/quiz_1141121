package com.example.quiz_1141121.req;

import java.time.LocalDate;
import java.util.List;

import com.example.quiz_1141121.entity.Question;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;


public class CreateReq {
	
	private String title;
	
	private String description;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@JsonAlias("start_date")
	private LocalDate startDate;
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	@JsonAlias("end_date")
	private LocalDate endDate;
	
	@JsonAlias({"is_published", "isPublished"})
	private boolean published;
	
	/* 因為問卷 對 題目； １對多
	 * 也可以直接用 CreateReq extneds Question 繼承
	 * 我們這邊使用 "包含"，因為１對多 所以我們用 List
	 * 在繼承中 我們會使用最多的 就是 "包含" */
//	private List<Question> questionList;
	// 👈 這裡建議改用一個簡單的 DTO，因為 Question Entity 包含 JPA 註解，
    // 直接拿來當 Request 接收有時會因為 quizId 沒傳而報錯。
	private List<Question> questionList;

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

	public List<Question> getQuestionList() {
		return questionList;
	}

	public void setQuestionList(List<Question> questionList) {
		this.questionList = questionList;
	}
	
	public static class QuestionReq { // 假設這是你接資料的 DTO
	    private int questionId;
	    private String question;
	    private String type;
	    private boolean required;
	    private String options; // 👈 這裡先用 List 接，再到 Service 轉 String
	    
		public int getQuestionId() {
			return questionId;
		}
		public void setQuestionId(int questionId) {
			this.questionId = questionId;
		}
		public String getQuestion() {
			return question;
		}
		public void setQuestion(String question) {
			this.question = question;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public boolean isRequired() {
			return required;
		}
		public void setRequired(boolean required) {
			this.required = required;
		}
		public String getOptions() {
			return options;
		}
		public void setOptions(String options) {
			this.options = options;
		}
	}
	
}

//💡 為什麼要這樣改？ (觀念解析)
//這就是所謂的 DTO (Data Transfer Object) 與 Entity 的分離：
//
//CreateReq.QuestionReq (DTO)：這是專門用來「接住」前端傳過來的資料的。它比較彈性，例如你的 options 欄位現在是個字串。
//
//Question (Entity)：這是對應資料庫表格的結構。
//
//因為 req.getQuestionList() 回傳的是 List<QuestionReq>，所以當你用 for(Question item : ...) 去跑時，
//Java 會說：「嘿！你不能把一個 QuestionReq 當作 Question 來用！」
