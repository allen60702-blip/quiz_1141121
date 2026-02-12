package com.example.quiz_1141121.res;

import com.example.quiz_1141121.entity.Question;

/* 因為也有其他 Res 用到 code / message，
 * 所以我們乾脆把這兩個屬性拉出 另建一個類別 存放，再來去繼承他(BasicRes) */
public class CreateRes extends BasicRes {
	
	private int questionId;

	public CreateRes() {
		super();
	}

	public CreateRes(int code, String message) {
		super(code, message);
	}

	public CreateRes(int code, String message, int questionId) {
		super(code, message);
		this.questionId = questionId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	

}
