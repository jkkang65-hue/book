<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>
<%@ page import="java.util.*,java.text.*" %>
<!doctype html>
<html lang="en">
<head>
<script src="//ajax.googleapis.com/ajax/libs/jquery/1.10.2/jquery.min.js"></script>
	<meta charset="UTF-8" />
	<title>글 목록</title>
	<style>
		@IMPORT url("${context}/css/common.css");
	</style>
	
</head>
<body>

<div id="boardContent">
<div><jsp:include page="../main/header.jsp"/></div>
<br /><br />
<jsp:include page="boardMenu.jsp" />

	<div id="rightContent">

		<div style="min-height: 600px">
			<table>
			<thead>
				<tr>
					<th>글 번호</th>
					<th>제목</th>
					<th>등록일</th>
					<th>아이디</th>
					<th>조회수</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="i" items="${list}">
					<tr>
					<!-- el 은 setter getter 개념이 아님. -->
						<td>${i.seqArticle}</td>
						<td><a href="/board/content.soso?seqArticle=${i.seqArticle}">${i.title}</a></td>
						<td>${i.postingDate}</td>
						<td>${i.id}</td>
						<td>${i.readCount}</td>
					</tr>			
				</c:forEach>
			</tbody>
			</table>
			<table style="border: 0px;">
			<!-- 페이징 / 어차피 지워야 됨. style 신경쓰지 않아도 됨. -->
				<tr class="footstyle">
					<td class="footstyle"></td>
					<td class="footstyle"  align="center">◀ 1 &#183; 2 &#183; 3 &#183; 4 &#183; 5 &#183; 6 &#183; 7 &#183; 8 &#183; 9 &#183; 10 ▶ ▶▶ </td><!-- 페이징 -->
					<td class="footstyle" width="10%" rowspan="2" align="right">
						<a href="${context}/views/board/boardWrite.jsp">글쓰기</a>
<%-- 					<input type="button" value="글쓰기" onclick="javascript:location.href='<%=request.getContextPath()%>/board/write.soso"/> --%>
					</td>
				</tr>
				<tr  class="footstyle">
					<td class="footstyle"></td>
					<td class="footstyle"><input type="search" />&nbsp;<input type="button" value="검 색" /></td>
				</tr>
			</table>
		</div>
	</div>
</div>
<div><jsp:include page="../main/footer.jsp"/></div>
</body>
</html>