<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>

<!doctype html>
	<html lang="en">
<head>
<script src="//ajax.googleapis.com/ajax/libs/jquery/1.10.2/jquery.min.js"></script>
<style>@IMPORT url("${context}/css/common.css");</style>
<meta charset="UTF-8" />
<title>약관동의</title>
</head>

<body>
<div><jsp:include page="../main/header.jsp"/></div>
<br /><br />


	<div id="reservationContent">

		<jsp:include page="memberMenu.jsp" />
		<section class="rightContent" style="min-height: 600px">
		
			<form action="${context}/member/joinForm.soso" name="form" method="get">
	
			<div class="mainTableOne"><h2>회원가입</h2></div>
			<hr>
			<div class="mainTableTwo">
			<h3>동네북 약관동의</h3>

				<table>
				<tr><td>
					<textarea rows="20" cols="150">텍스트 내용</textarea>
					<br><br>  <input type="checkbox" name="req"> 개인정보 수집 및 이용에
							동의합니다.
						<input type="button" value="동의" onclick="chk()" /></td></tr>
				</table>
				
				</div>
			</form>
		</section>
	</div>
	
	
	<div><jsp:include page="../main/footer.jsp"/></div>	
	
</body>

<script src="${context}/js/member/agree.js"></script>
<script type="text/javascript">
</script>

</html>
