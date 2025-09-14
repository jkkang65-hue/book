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
	<title>글 삭제 페이지</title>
	<style type="text/css">
	@IMPORT url("${context}/css/common.css");</style>
	
</head>
<body>
<div><jsp:include page="../main/header.jsp"/></div>
	<table>
		<tr>
			<td>삭제 하시겠습니까? </td>
		</tr>
		<tr>
			<td><button><a href="/board/delete.soso?seq_Article=${seqArticle}">예</a></button>&nbsp;&nbsp;&nbsp;&nbsp;
			<button onclick="javascript:history.back()">아니오</button></td> <!-- 추후에 이미지로 바꿀 것. -->
		</tr>
	</table>
	<div>
	<jsp:include page="../main/footer.jsp"/>
	</div>
</body>
</html>