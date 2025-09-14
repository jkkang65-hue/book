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
		
		<form action="${context}/board/write.soso">
			<table>
			 	<colgroup>
					<col width="150px" />
					<col width="700px" />
				</colgroup>
				<thead>
					<tr>
						<th colspan="2" align="left">게시판 선택&nbsp;&nbsp;
							<select name="boardCateNum" id="boardCateNum"><!-- 게시판을 선택한다. -->
								<option value="1">literature</option>
								<option value="2">philosophy</option>
								<option value="3">science</option>
								<option value="4">technology</option>
							</select>&nbsp;&nbsp;&nbsp;&nbsp;
							카테고리 선택&nbsp;&nbsp;
							<select name="category" id="category"><!-- 카테고리를을 선택한다. -->
								<option value="novel">novel</option>
								<option value="poem">poem</option>
								<option value="essay">essay</option>
								<option value="biography">biography</option>
								<option value="dissertation">dissertation</option>
								<option value="explanation">explanation</option>
							</select>&nbsp;&nbsp;&nbsp;&nbsp;
							작성자&nbsp;&nbsp;<input type="text" name="id" id="id" />
							조회수&nbsp;&nbsp;<input type="text" name="readCount" id="readCount" /> <!-- 설정하는 법 모름 -->
						</th>
					</tr>
				</thead>
					<tbody>
						<tr>
							<td class="column">제목</td>
							<td class="valueField"><input type="text" id="title" name="title" style="width:75%;"/></td>
						</tr>
						<tr>
							<td class="column">내용</td>
							<td class="valueField"><textarea name="content" id="content" cols="100" rows="30" maxlength="100"   id="content" name="content" style="resize:none;"></textarea></td>
						</tr>
<!---------------------------------------------------- 
						<tr>
							<td class="column">공개유무</td>
							<td class="valueField">공 개 <input type="radio" id="open" name="open" value="yes" checked="checked"/>&nbsp;&nbsp;&nbsp;비공개 <input type="radio" id="open" name="open" value="no"/></td>
						</tr>
----------------------------------------------------->
						<tr>
							<td class="column">파일첨부</td> <!-- 임시 -->
							<td class="valueField">
<!-- 							<input type=file id="fileSrc" name="fileSrc"></td> -->
								<input type="text" id="fileSrc" name="fileSrc" style="width:75%;"/></td>
						</tr>
						<tr>
							<td colspan="2" style="text-align: center"><input type="submit" value="확인" /><input type="reset" value="취소" onclick="javascript:history.back();"/></td>
						</tr>
					</tbody>
			</table>
		</form>
	</section>
</article>
<div><jsp:include page="../main/footer.jsp"/></div>	
</body>
</html>