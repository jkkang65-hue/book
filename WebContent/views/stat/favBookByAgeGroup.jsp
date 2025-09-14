<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>     
<c:set var="context" value="<%=request.getContextPath() %>" />

<!doctype html>
<html lang="en">
<head>
	<meta charset="UTF-8" />
	<title>통계 페이지</title>
	
	<style>
		/* @IMPORT url("${context}/css/stat/favBookByAgeGroup.css"); */
		@IMPORT url("${context}/css/common.css");
		
	</style>

	<!-- JQuery -->
	<script src="http://ajax.googleapis.com/ajax/libs/jquery/1.8.2/jquery.min.js"></script>
	
	<!-- JQuery UI -->
	<link rel="stylesheet" href="//code.jquery.com/ui/1.11.4/themes/smoothness/jquery-ui.css">
	<script src="//code.jquery.com/ui/1.11.4/jquery-ui.js"></script>
	
</head>
<body>
	
<jsp:include page="/views/main/header.jsp"/>
<jsp:include page="/views/stat/part/snb.jsp" />
<jsp:include page="/views/stat/part/favBookByAgeGroup_center.jsp"/>	
<jsp:include page="/views/main/footer.jsp" />



	
</body>
</html>