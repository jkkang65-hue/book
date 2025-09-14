<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>
<!doctype html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>예약 페이지</title>
<style>

@IMPORT
	url("<%=request.getContextPath()%>/css/reservation/reservation-common.css");
</style>
<script src="//ajax.googleapis.com/ajax/libs/jquery/1.10.2/jquery.min.js"></script>

</head>
<body>
<div><jsp:include page="../main/header.jsp"/></div>
<article id="reservationContent">

	<jsp:include page="reservationMenu.jsp" />
	
	
	<section class="rightContent">
		<form action="<%=request.getContextPath()%>/result.soso" method="get" style="height: 500px">
			<input type="hidden" name="memberId" value="ABC111"/>
			
			<br /><br />
			<b style="font-size: 32px">예약일</b>
			<br /> <br />
				<b style="font-size: 21px">최대 예약일은 7일간 입니다.</b>
				<br /><br />
				<label for="wanted" style="font-size: 18px">원하는 예약일</label>
			
				<input id="wanted" name="wanted" type="date" /> <!-- date month week time datetime -->
					<!-- <input type="time" name="time" id="time" /> -->
			
			<br /><br />
			<b style="font-size: 32px">열람실 예약 자리</b>
				<br /><br />
				<div>
				<table style="margin: 0 auto" >
					<c:forEach var="seat" items="${seatList }">
						<tr>
							<td>
								<c:choose>
								
									<c:when test="${seat.reserved eq 'true' }">
										<button id="${seat.seatNo }" name="seatNo" value="${seat.seatNo }" disabled>${seat.seatName }</button>	
									</c:when>
									<c:otherwise>
										<button id="${seat.seatNo }" name="seatNo" value="${seat.seatNo }">${seat.seatName }</button>
									</c:otherwise>
								
								</c:choose>
								
							</td>
						</tr>
					</c:forEach>
				
				</table>
				</div>
			<!-- <input type="submit" value="등록" /> -->
		</form>
	</section>

</article>
<div><jsp:include page="../main/footer.jsp"/></div>	
<script type="text/javascript">
	$(function() { /*자바에서 메인메소드 같은 역할*/
		$('button').hover(function() {
			$(this).append($('<span>예약가능</span>'));
			},
		function() {
			$(this).find('span:last').remove();
			}	
		);
	
	});
</script>
</body>
</html>
