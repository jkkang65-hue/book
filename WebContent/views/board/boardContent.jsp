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
	<title>게시글 쓰기</title>
	<style>
		@IMPORT url("${context}/css/common.css");
		
		.footstyle{
			border-bottom: 0px;
			border-top: 0px;
		}
	</style>
</head>
<body>
<div><jsp:include page="../main/header.jsp"/></div>
<br /><br />

<!-- 작성일, 글 고유번호 제외하고 7개의 값이 넘어가야 됨. -->

<article id="boardContent">

	<jsp:include page="boardMenu.jsp" />

	<section id="rightContent">
		<table>
		 	<colgroup>
				<col width="150px" />
				<col width="700px" />
			</colgroup>
			<thead>
				<tr>
					<th colspan="2" align="left">
						글번호&nbsp;&nbsp;${articleInfo.seqArticle}
						&nbsp;&nbsp;&nbsp;&nbsp;
						게시판&nbsp;&nbsp;${articleInfo.boardCateNum}
						&nbsp;&nbsp;&nbsp;&nbsp;
						카테고리&nbsp;&nbsp;${articleInfo.category}
						&nbsp;&nbsp;&nbsp;&nbsp;
						작성자&nbsp;&nbsp;${articleInfo.id}
						조회수&nbsp;&nbsp;${articleInfo.readCount}<!-- 설정하는 법 모름 -->
					</th>
				</tr>
			</thead>
				<tbody>
					<tr>
						<td class="column">제목</td>
						<td class="valueField">${articleInfo.title}</td>
					</tr>
					<tr>
						<td class="column">내용</td>
						<td class="valueField">${articleInfo.content}</td>
					</tr>
<!---------------------------------------------------- 
						<tr>
							<td class="column">공개유무</td>
							${open}</td>
						</tr>
----------------------------------------------------->
					<tr>
						<td class="column">파일첨부</td> <!-- 임시 -->
						<td class="valueField">${articleInfo.fileSrc}</td>
					</tr>
					<tr>
						<td colspan="2" style="text-align: center"><a href="${context}/board/modify.soso?seq_Article=${articleInfo.seqArticle}">수정</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<a href="${context}/board/delete.soso?seq_Article=${articleInfo.seqArticle}">삭제</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						<a href="${context}/board/list.soso">목록</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
					</tr>
				</tbody>
		</table>
	</section>
</article>
<div><jsp:include page="../main/footer.jsp"/></div>	
</body>
</html>