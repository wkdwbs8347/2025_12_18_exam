package com.example.exam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.exam.dao.UsrArticleDao;
import com.example.exam.dto.Article;

@Service
public class UsrArticleService {
	
	private final UsrArticleDao usrArticleDao;
	
	public UsrArticleService (UsrArticleDao usrArticleDao) {
		this.usrArticleDao = usrArticleDao;
	}
	
	// 글 작성
	public void doWrite(String title, String content, String userId) {
		this.usrArticleDao.doWrite(title, content, userId);
	}
	
	// 게시글 리스트
	public List<Article> getArticleList() {
		return this.usrArticleDao.getArticleList();
	}

	public Article getArticleById(String id) {
		return this.usrArticleDao.getArticleById(id);
	}
}