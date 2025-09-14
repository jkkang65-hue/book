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
<title>회원가입</title>
</head>

<body>
	<div><jsp:include page="../main/header.jsp" /></div>
	<br />
	<br />

	<article id="reservationContent">

		<jsp:include page="memberMenu.jsp" />
		<section class="rightContent" style="min-height: 600px">

			<div class="mainTableOne"><h2>회원가입</h2></div>
			<hr>
			<div class="mainTableTwo">
			<h3>개인정보 입력</h3>
			
				<form action="${context}/member/join.soso" name="form" method="post">
					<table class="joinTable">
						<tr>
							<td>ID</td>
							<td><input id="id" type="text" name="id"
								class="col-lg-2 control-label" size="25" maxlength="15"
								name="id" data-rule-required="true"
								placeholder="알파벳, 숫자만 입력하세요 "></td>
						</tr>
						<tr>
							<td>비밀번호</td>
							<td><input id="pass" type="password" size="25" maxlength="15"
								name="pass" placeholder="패스워드"></td>
						</tr>
						<tr>
							<td>비밀번호 확인</td>
							<td><input id="pass2" type="password" size="25" maxlength="15"
								name="pass2" onblur="passchk()">&nbsp;
								
								<input type="text" style="border-width: 0px" size="20"
								readonly="readonly"></td>
						</tr>
						<tr>
							<td>이름</td>
							<td><input id="name" type="text" size="25"
								maxlength="12" name="name" placeholder="한글만 입력 가능"></td>
						<tr>
							<td>이메일</td>
							<td><input id="email" type="text" 
								name="email"  placeholder="이메일"
								maxlength="30" size="25"></td>
						</tr>
						<tr>
							<td>이메일 수신여부</td>
							<td><input type="radio" name="sent" value="0"
								checked="checked"> 수신함&nbsp;&nbsp; 
								<input type="radio"
								name="sent" value="1"> 수신거절</td>
						</tr>
						<tr>
							<td>휴대폰</td>
							<td><input id="ph" type="text" name="ph"
								class="form-control onlyNumber" 
								placeholder="-를 제외하고 숫자만 입력"
								maxlength="11" size="25"></td>
						</tr>
						<tr>
							<td>성별</td>
							<td><input type="radio" name="gender" value="0"
								checked="checked"> 남자&nbsp;&nbsp; 
								<input type="radio"
								name="gender" value="1"> 여자</td>
						</tr>
						<tr>
							<td>생년월일</td>
							<td><input id="birth" name="birth" type="date"></td>
						</tr>
						<tr>
							<td>주소</td>
							<td><input id="address" type="text" name="address" size="25"
								maxlength="50" placeholder="(시/도)만 입력"></td>
						</tr>
						<tr>
							<td><input type="image"
								src="${context}/images/member/btnJoin.png"
								onclick="sendIt();  return false;"></td>

							<td><input type="image"
								src="${context}/images/member/btnCancle.png"
								onclick="${context}/member/loginForm.soso"></td>
						</tr>

					</table>

				</form>
			</div>
		</section>
	</article>
<div><jsp:include page="../main/footer.jsp" /></div>

<script src="${context}/js/member/joinForm.js"></script>
<script type="text/javascript">

</script>

</body>
</html>


<!-- 


 $('#regBtn').click(function() {
	

	if($('#userId:text').val() =="") {
			alert("아이디를 입력하세요.");
			return false ;

		if( $("#pwd:password").val() == "" ||
			$("#pwdConfirm:password").val() == ""){
			alert("암호를 입력하세요.");
			return ;
		}
		if( $("#pwd:password").val() !=
			$("#pwdConfirm:password").val()){
			alert("암호가 일치하지 않습니다.");
			return ;
			
		}
		
		if( $("#userName:text").val() == ""){
			alert("이름을 입력하세요.");
			return ;
		}
		
		if( $("#userEmail:text").val() == ""){
			alert("이메일을 입력하세요.");
			return ;
		}
		
		if( $("#userPhone:text").val() == ""){
			alert("휴대전화 번호를 입력하세요.");
			return ;
		}
		
		if( $("#userBirth:date").val() == ""){
			alert("생년월일을 입력하세요.");
			return ;
		}
		
		if( $("#userAddress:text").val() == ""){
			alert("주소를 입력하세요.");
			return ;
		}
		
		}
		alert(userName+"님 회원 가입을 축하합니다.");

}); 

	$('#regBtn').click(function() {selector.regBtn();});
	$('#resetBtn').click(function() {selector.resetBtn();});
	$('#cancleBtn').click(function() {selector.cancleBtn();}); 

 -->