<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="context" value="<%=request.getContextPath()%>" />

<aside id="leftSnb">
	<ul>
		<li><a href="#">공지사항</a></li>
		<li><a href="${context }/board/list.soso">자유게시판</a></li>
	</ul>
</aside>