<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="context" value="<%=request.getContextPath()%>" />

<aside id="leftSnb">
	<ul>
		<li><a href="${context }/reservation.soso">예약</a></li>
		<li><a href="${context }/result.soso">예약확인</a></li>
	</ul>
</aside>