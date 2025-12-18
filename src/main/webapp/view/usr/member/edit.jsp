<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/view/usr/common/header.jsp" %>

<script>
	const submitForm = function(el) {
		el.name.value = el.name.value.trim();
		el.loginId.value = el.loginId.value.trim();
		el.loginPw.value = el.loginPw.value.trim();
		el.loginPwChk.value = el.loginPwChk.value.trim();
		
		if (el.name.value.length == 0) {
			alert('이름을 입력해주세요');
			el.name.focus();
			return false;
		}
		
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
		
		if (el.loginPw.value != el.loginPwChk.value) {
			alert('비밀번호가 일치하지 않습니다');
			el.loginPw.focus();
			el.loginPw.value="";
			el.loginPwChk.value="";
			return false;
		}
		
		return true;
	}
</script>

	<div class="tableBox">
		<h1>회원정보수정</h1>
		<form action="/usr/member/doEdit" method="post" onsubmit="return submitForm(this)">
			<table class="table">
				<tr>
					<th>이름</th>
					<td><input name="name" type="text" value="${member.getName() }"/></td>
				</tr>
				<tr>
					<th>아이디</th>
					<td><input name="loginId" type="text" value="${member.getLoginId() }"/></td>
				</tr>
				<tr>
					<th>비밀번호변경</th>
					<td><input name="loginPw" type="password" value="${member.getLoginPw() }"/></td>
				</tr>
				<tr>
					<th>비밀번호확인</th>
					<td><input name="loginPwChk" type="password" /></td>
				</tr>
				<tr>
					<td class="btnBox"><button class='joinBtn'>정보수정</button></td>
				</tr>
			</table>
		</form>
		<div class="backBtnBox">
		<button onclick="history.back();">뒤로</button>
		</div>
	</div>
<%@ include file="/view/usr/common/footer.jsp" %>