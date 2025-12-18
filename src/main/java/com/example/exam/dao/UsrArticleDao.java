package com.example.exam.dao;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.exam.dto.Article;

@Mapper
public interface UsrArticleDao {
	
	@Insert("""
			INSERT INTO article (title, content, memberId)
			VALUES (#{title}, #{content}, #{userId})
			""")
	void doWrite(String title, String content, String userId);
	
	// 게시글 리스트
	@Select("""
			SELECT * 
				FROM article
				ORDER BY id DESC;
			""")
	List<Article> getArticleList();
	
	// 게시글 상세
	@Select("""
			SELECT a.* , m.name
				FROM article AS a
				JOIN `member` AS m
				ON a.memberId = m.id
				WHERE a.id = #{id};
			""")
	Article getArticleById(String id);

}
