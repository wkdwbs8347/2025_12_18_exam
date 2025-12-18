<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/view/usr/common/header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="tableBox">
	<h1>게시글 리스트</h1>
	<form action="">
		<table class="table">
			<tr>
				<th>제목</th>
				<th>내용</th>
				<th>작성일</th>
			</tr>
			<c:forEach items="${articles }" var="article">
			<tr>
				<td><a href="/usr/article/detail?id=${article.id }">${article.title }</a></td>
				<td>${article.content }</td>
				<td>${article.regDate }</td>
			</tr>
			</c:forEach>
		</table>
	</form>
</div>
<%@ include file="/view/usr/common/footer.jsp" %>