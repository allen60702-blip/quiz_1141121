package com.example.quiz_1141121.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_1141121.req.CreateReq;
import com.example.quiz_1141121.req.DeleteReq;
import com.example.quiz_1141121.req.FillinReq;
import com.example.quiz_1141121.req.UpdateReq;
import com.example.quiz_1141121.res.BasicRes;
import com.example.quiz_1141121.res.CreateRes;
import com.example.quiz_1141121.res.GetQuestionRes;
import com.example.quiz_1141121.res.GetQuizRes;
import com.example.quiz_1141121.res.UpdateRes;
import com.example.quiz_1141121.service.FillinService;
import com.example.quiz_1141121.service.QuizService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") // 允許 Angular 跨域呼叫
public class QuizController {
	
	@Autowired
	private QuizService quizService;
	
	@Autowired
	private FillinService fillinService;
	
	@PostMapping("quiz/create")
	public CreateRes create(@RequestBody CreateReq req) {
		// 👈 加入這行，測試前端傳過來的 title 是否正確顯示在 Eclipse 控制台
	    System.out.println(">>> 收到前端請求！問卷標題為: " + req.getTitle());
		return quizService.create(req);
	}
	
	// 取得列表頁
	@GetMapping("quiz/getAll")
	public GetQuizRes getQuizList() {
		return quizService.getQuizList();
	}
	
	/* API 的路徑： http://localhost:8080/quiz/get_question_list?quizId=1
	 * ?quizId 是 @RequestParam("quizId") 裡面的 quizId */
	@GetMapping("quiz/get_question_list")
	public GetQuestionRes getQuestionList(@RequestParam("quizId") int quizId) {
		return quizService.getQuestionList(quizId);
	}
	
	@PostMapping("quiz/update")
	public UpdateRes update(@RequestBody UpdateReq req) {
		return quizService.update(req);
	}
	
	// 刪除多筆
	@PostMapping("quiz/delete")
	public BasicRes delete(@RequestBody DeleteReq req) {
		return quizService.delete(req);
	}
	
	// 刪除一筆
	/* API 的路徑： http://localhost:8080/quiz/delete?quizId=1
	 * ?後面的 quizId 指的是 @RequestParam 中的字串值 */
	@GetMapping("quiz/delete")
	public BasicRes delete(@RequestParam("quizId") int quizId) {
		return quizService.delete(quizId);
	}
	
	@PostMapping("quiz/fillin")
	public BasicRes fillin(@RequestBody FillinReq req) {
		return fillinService.fillin(req);
	}

}
