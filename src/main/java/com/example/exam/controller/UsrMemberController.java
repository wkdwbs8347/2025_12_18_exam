package com.example.exam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.exam.dto.Member;
import com.example.exam.service.UsrMemberService;
import com.example.exam.util.Util;

import jakarta.servlet.http.HttpSession;

@Controller
public class UsrMemberController {
	
	private final UsrMemberService usrMemberService;
	
	public UsrMemberController(UsrMemberService usrMemberService) {
		this.usrMemberService = usrMemberService;
	}
	
	@GetMapping("/usr/member/join")
	public String join() {
		return "/usr/member/join";
	}
	
	@PostMapping("/usr/member/doJoin")
	@ResponseBody
	public String doJoin(String name, String loginId, String loginPw) {
		
		Member member = this.usrMemberService.getMemberByLoginId(loginId);
		
		if (member != null) {
			return Util.jsReplace("이미 가입된 회원입니다", "hb");
		}
		
		this.usrMemberService.doJoin(name, loginId, loginPw);
		
		return Util.jsReplace("회원가입이 완료되었습니다", "/");
	}
	
	@GetMapping("/usr/member/login")
	public String login() {
		return "/usr/member/login";
	}
	
	@PostMapping("/usr/member/doLogin")
	@ResponseBody
	public String doLogin(String loginId, String loginPw, HttpSession session) {
		
		Member member = this.usrMemberService.getMemberByLoginId(loginId);
		
		if(member == null) {
			return Util.jsReplace("존재하지 않는 회원입니다", "hb");
		}
		
		if(!loginPw.equals(member.getLoginPw())) {
			return Util.jsReplace("비밀번호가 일치하지 않습니다", "hb");
		}
		
		session.setAttribute("loginId", loginId);
		session.setAttribute("userId", member.getId());
		
		return Util.jsReplace("로그인 성공!", "/");
	}
	
	@GetMapping("/usr/member/logout")
	@ResponseBody
	public String logout(HttpSession session) {
		
		session.invalidate();
		
		return Util.jsReplace("로그아웃 성공!", "/");
	}
	
	@GetMapping("/usr/member/mypage")
	public String mypage(HttpSession session, Model model) {
		
		String loginId = (String) session.getAttribute("loginId");
		
		Member member = this.usrMemberService.getMemberByLoginId(loginId);
		model.addAttribute("member", member);
		
		return "/usr/member/mypage";
	}
	
	@GetMapping("/usr/member/edit")
	public String edit(HttpSession session, Model model) {
		
		String loginId = (String) session.getAttribute("loginId");
		
		Member member = this.usrMemberService.getMemberByLoginId(loginId);
		model.addAttribute("member", member);
		
		return "/usr/member/edit";
	}
	
	@PostMapping("/usr/member/doEdit")
	@ResponseBody
	public String doEdit(String name, String loginId, String loginPw, HttpSession session) {
		
		String exLoginId = (String) session.getAttribute("loginId");
		this.usrMemberService.updateUser(name, loginId, loginPw, exLoginId);
		
		return Util.jsReplace("정보가 수정되었습니다", "/usr/member/mypage");
	}
	
	
}
