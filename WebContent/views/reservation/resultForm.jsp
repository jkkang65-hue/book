<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="context" value="<%=request.getContextPath() %>" />

<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>예약 확인 페이지</title>

<style>
@import
	url("<%=request.getContextPath()%>/css/reservation/reservation-common.css")
	;
</style>

</head>
<body>
<div><jsp:include page="../main/header.jsp"/></div>

	<article id="reservationContent">

		<jsp:include page="/views/reservation/reservationMenu.jsp" />

		<section class="rightContent">

			<div>
			<br /><br />
				<b style="font-size: 32px">예약 완료</b>
				<form action="${context}/del.soso">	
					<table>
						<c:forEach var = "i" items="${list }">
							<tr>
								<td>${i.rNo}</td>
								<td>${i.seatNo}</td>
								<td>${i.id}</td>
								<td>${i.rDate}</td>
								<td>
									<input type="checkbox" name="resNo" value="${i.rNo}"/>
								</td>
							</tr>					
						</c:forEach>
					</table>
					
					<input type="submit" value="예약 취소" />
				</form>
							
					
			</div>

			
		</section>

	</article>
<div><jsp:include page="../main/footer.jsp"/></div>
</body>
</html>