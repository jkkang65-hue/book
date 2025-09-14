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
<title>로그인</title>
</head>

<body>
	<div><jsp:include page="../main/header.jsp" /></div>
	<br />
	<br />

	<div id="reservationContent">
		
			<jsp:include page="memberMenu.jsp" />
		<section class="rightContent" style="min-height: 550px">
			<form action="${context}/member/loginProc.soso" name="form"  method="post">
			<div class="mainTableOne"><h2>로그인</h2></div>
			<hr>
			<div class="mainTableTwo">
				<h3>동네북에 오신것을 환영합니다.</h3>

					<table>
						<tr>
							<td><input type='text' id='id' name="id" size='20'placeholder='아이디' /></td>
							<td rowspan='2'><input type="image" src="${context}/images/member/btnLogin.png" onclick="loginChk(); return false;"/>
						</tr>
						<tr>
							<td><input type='password' name="pass" id='pass' size='20'placeholder='비밀번호' /></td>
						</tr>
						
						
						<tr>
							<td style='text-align: left;'>
							<a href="#"onclick="searchId('${context}/member/searchIdForm.soso')"> 아이디</a> / 
							<a href="#"onclick="searchPass('${context}/member/searchPassForm.soso')">비밀번호 찾기</a>
							</td>
							
							<td style='text-align: right;'>
							<a href="${context}/member/agree.soso">회원가입</a>
									

							</td>
						</tr>
					</table>
					
					</div>
				</form>
			
		</section>



	</div>

	<div><jsp:include page="../main/footer.jsp" /></div>

</body>

<script src="${context}/js/member/loginForm.js"></script>
<script type="text/javascript">
</script>


</html>

						
			