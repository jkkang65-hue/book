<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>
<!doctype html>
<html lang="en">
<head>
<script src="//ajax.googleapis.com/ajax/libs/jquery/1.10.2/jquery.min.js"></script>
	<meta charset="UTF-8" />
	<title>사이드 메뉴</title>
	<style>
		@IMPORT url("${context}/css/common.css");
	</style>
</head>
<body>
	<aside id="leftSnb" style="float: left">
	<p><a href="#" style="font-size: 32px">공지사항</a></p> <!-- 지금 현재 proto type의 게시판만 있음. -->
	<br /><br />
	<p><a href="#" style="font-size: 32px">자유게시판</a></p>
</aside>
</body>
</html>