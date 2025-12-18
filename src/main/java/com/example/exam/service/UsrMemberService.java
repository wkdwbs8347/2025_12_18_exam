package com.example.exam.service;

import org.springframework.stereotype.Service;
import com.example.exam.dao.UsrMemberDao;
import com.example.exam.dto.Member;

@Service
public class UsrMemberService {
	
	private final UsrMemberDao usrMemberDao;
	
	public UsrMemberService (UsrMemberDao usrMemberDao) {
		this.usrMemberDao = usrMemberDao;
	}
	
	// 회원 존재 여부
	public Member getMemberByLoginId(String loginId) {
		return this.usrMemberDao.getMemberByLoginId(loginId);
	}
	
	// 회원가입
	public void doJoin(String name, String loginId, String loginPw) {
		this.usrMemberDao.doJoin(name, loginId, loginPw);
	}
	
	// 정보수정
	public void updateUser(String name, String loginId, String loginPw, String exLoginId) {
		this.usrMemberDao.updateUser(name, loginId, loginPw, exLoginId);
	}
	

}
