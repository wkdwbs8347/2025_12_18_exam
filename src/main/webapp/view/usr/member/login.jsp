<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/view/usr/common/header.jsp" %>

<script>
	const submitForm = function(el) {
		el.loginId.value = el.loginId.value.trim();
		el.loginPw.value = el.loginPw.value.trim();
		
		if (el.loginId.value.length == 0) {
			alert('아이디를 입력해주세요');
			el.loginId.focus();
			return false;
		}
		
		if (el.loginPw.value.length == 0) {
			alert('비밀번호를 입력해주세요');
			el.loginPw.focus();
			return false;
		}
		
		return true;
	}
</script>

	<div class="tableBox">
		<h1>로그인</h1>
		<form action="/usr/member/doLogin" method="post" onsubmit="return submitForm(this)">
			<table class="table">
				<tr>
					<th>아이디</th>
					<td><input name="loginId" type="text" /></td>
				</tr>
				<tr>
					<th>비밀번호</th>
					<td><input name="loginPw" type="password" /></td>
				</tr>
				<tr>
					<td><button>로그인</button></td>
				</tr>
			</table>
		</form>
	</div>
<%@ include file="/view/usr/common/footer.jsp" %>