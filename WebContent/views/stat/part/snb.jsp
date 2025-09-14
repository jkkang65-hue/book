<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="context" value="<%=request.getContextPath()%>" />

<aside id="leftSnb">
	<ul>
		<li><a href="${context }/stat/favBookByAge.soso">나이대별 통계</a></li>
		<li><a href="${context }/stat/favBookByCat.soso">분류별 통계</a></li>
	</ul>
</aside>