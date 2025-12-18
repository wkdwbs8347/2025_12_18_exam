<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/view/usr/common/header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="tableBox">
	<h1>게시글 상세</h1>
	<form action="">
		<table class="table">
			<tr>
				<th>작성자</th>
				<th>제목</th>
				<th>내용</th>
				<th>작성일</th>
			</tr>
			<tr>
				<td>${article.name }</td>
				<td>${article.title }</td>
				<td>${article.content }</td>
				<td>${article.regDate }</td>
			</tr>
		</table>
	</form>
	<div><button onclick="history.back();">뒤로</button></div>
</div>
<%@ include file="/view/usr/common/footer.jsp" %>