package com.example.exam.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.exam.dto.Article;
import com.example.exam.service.UsrArticleService;
import com.example.exam.util.Util;

import jakarta.servlet.http.HttpSession;

@Controller
public class UsrArticleController {
	
	private final UsrArticleService usrArticleService;
	
	public UsrArticleController(UsrArticleService usrArticleService) {
		this.usrArticleService = usrArticleService;
	}

	@GetMapping("/usr/article/write")
	@ResponseBody
	public String write(HttpSession session) {
		
		String loginid = (String) session.getAttribute("loginId");
		if (loginid == null) {
			return Util.jsReplace("로그인해야 작성가능합니다", "/usr/member/login");
		}
		
		return "/usr/article/write";
	}
	
	@PostMapping("/usr/article/doWrite")
	@ResponseBody
	public String doWrite(String title, String content, HttpSession session) {
		
		String userId = (String) session.getAttribute("userId");
		
		this.usrArticleService.doWrite(title, content, userId);
		
		return Util.jsReplace("글 작성 완료", "/usr/article/list"); // 나중에 경로 리스트페이지로
	}
	
	@GetMapping("/usr/article/list")
	public String list(Model model) {
		
		List<Article> articles = this.usrArticleService.getArticleList();
		
		model.addAttribute("articles", articles);
		
		return "/usr/article/list";
	}
	
	@GetMapping("/usr/article/detail")
	public String detail(String id, Model model) {
		
		Article article = this.usrArticleService.getArticleById(id);
		
		model.addAttribute("article", article);
		
		return "/usr/article/detail";
	}
}
