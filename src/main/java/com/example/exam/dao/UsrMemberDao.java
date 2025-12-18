package com.example.exam.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.exam.dto.Member;

@Mapper
public interface UsrMemberDao {
	
	// 회원 존재 여부
	@Select("""
			SELECT *
				FROM member
				WHERE loginId = #{loginId}
			""")			
	Member getMemberByLoginId(String loginId);
	
	// 회원등록
	@Insert("""
			INSERT INTO member (name, loginId, loginPw)
			VALUES (#{name}, #{loginId}, #{loginPw})
			""")
	void doJoin(String name, String loginId, String loginPw);
	
	// 회원수정
	@Update("""
			UPDATE member
			SET name = #{name}
				, loginId = #{loginId}
				, loginPw = #{loginPw}
			WHERE loginId = #{exLoginId}
			""")
	void updateUser(String name, String loginId, String loginPw, String exLoginId);

}
