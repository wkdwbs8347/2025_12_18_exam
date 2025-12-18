<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="/css/main.css" />
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.7.1/jquery.min.js" integrity="sha512-v2CJ7UaYy4JwqLDIrZUI/4hqeoQieOmAZNXBeQyjo21dadnwR+8ZaIJVT8EE2iyI61OV8e6M8PP2/4hpQINQ/g==" crossorigin="anonymous" referrerpolicy="no-referrer"></script>
<meta charset="UTF-8">
<title>${pageTitle }</title>
</head>
<body>
	<nav class="menu">
		<ul class="menubar">
			<li class="home"><a href="/usr/home/main">홈</a></li>
			<li class="list"><a href="/usr/article/list">리스트</a></li>
		<c:if test="${sessionScope.loginId != null }">
			<li class="write"><a href="/usr/article/write">글쓰기</a></li>
			<li class="mypage"><a href="/usr/member/mypage">마이페이지</a></li>
			<li class="logout"><a href="/usr/member/logout">로그아웃</a></li>
		</c:if>
		<c:if test="${sessionScope.loginId == null }">
			<li class="join"><a href="/usr/member/join">회원가입</a></li>
			<li class="login"><a href="/usr/member/login">로그인</a></li>
		</c:if>
		</ul>
	</nav>
