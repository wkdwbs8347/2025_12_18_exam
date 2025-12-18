<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ include file="/view/usr/common/header.jsp" %>

<script>
	const submitForm = function(el) {
		el.title.value = el.title.value.trim();
		el.content.value = el.content.value.trim();
		
		if (el.title.value.length == 0) {
			alert('제목을 입력해주세요');
			el.title.focus();
			return false;
		}
		
		if (el.content.value.length == 0) {
			alert('내용을 입력해주세요');
			el.content.focus();
			return false;
		}
		
		return true;
	}
</script>
	
	<div class="tableBox">
		<h1>게시글작성</h1>
		<form action="/usr/article/doWrite" method="post" onsubmit="return submitForm(this)">
			<table class="table">
				<tr>
					<th>제목</th>
					<td><input name="title" type="text" /></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea name="content"></textarea></td>
				</tr>
				<tr>
					<td><button>작성</button></td>
				</tr>
			</table>
		</form>
	</div>
<%@ include file="/view/usr/common/footer.jsp" %>