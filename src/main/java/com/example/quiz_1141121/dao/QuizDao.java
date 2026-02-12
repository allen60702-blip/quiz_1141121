package com.example.quiz_1141121.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.quiz_1141121.entity.Quiz;

@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer>{
	
	// 新增問卷
	@Modifying
	@Transactional
	@Query(value = "insert into quiz (title, description, start_date, end_date, is_published) "
			+ " values (?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
	public void insert(String title, String description, LocalDate startDate, //
			LocalDate endDate, boolean published);
	
	// 查詢ID
	@Query(value = "select max(id) from quiz", nativeQuery = true)
	public int getMaxId();
	
	// 取得所有
	@Query(value = "select * from quiz", nativeQuery = true)
	public List<Quiz> getAll();
	
	// 取得 單一筆資料
	@Query(value = "select * from quiz where id = ?1", nativeQuery = true)
	public Quiz getById(int id);
	
	@Modifying
	@Transactional
	@Query(value = "update quiz set title = ?2, description = ?3, startDate = ?4, "//
			+ " endDate = ?5, is_published = ?6 where id = ?1", nativeQuery = true)
	public void update(int id, String title, String description, LocalDate startDate, //
			LocalDate endDate, boolean published);
	
	/* 假設 idList = [1, 2, 3]
	 * SQL 語法： delete from quiz where id in(1, 2, 3)
	 * 刪除多筆 */
	@Modifying
	@Transactional
	@Query(value = "delete from quiz where id in(?1)", nativeQuery = true)
	public void delete(List<Integer> idList);
	
	/* 刪除一筆 */
	@Modifying
	@Transactional
	@Query(value = "delete from quiz where id = ?1", nativeQuery = true)
	public void delete(int id);
	
//	@Query(value = "insert into quiz (title, description, start_date, end_date, is_published) "
//			+ " values (?1, ?2, ?3, ?4, ?5) on duplicate key update", nativeQuery = true)
//	public void upsertTitle(String title, String description, LocalDate startDate, //
//			LocalDate endDate, boolean isPublished, int quizId);
	
//	// 查詢ID
//	@Query(value = "select * from quiz where id = ?", nativeQuery = true)
//	public Quiz getById(String quizId);

}
