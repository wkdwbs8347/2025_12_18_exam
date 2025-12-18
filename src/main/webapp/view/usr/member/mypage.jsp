<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ include file="/view/usr/common/header.jsp" %>

<div class="tableBox">
	<h1>마이페이지</h1>
	<form action="">
		<table class="table">
			<tr>
				<th>이름</th>
				<td>${member.getName() }</td>
			</tr>
			<tr>
				<th>아이디</th>
				<td>${member.getLoginId() }</td>
			</tr>
			<tr>
				<th>비밀번호</th>
				<td>********</td>
			</tr>
			<tr>
				<td><a class="btn" href="/usr/member/edit">정보수정</a></td>
			</tr>
		</table>
	</form>
</div>
<%@ include file="/view/usr/common/footer.jsp" %>