<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="context" value="<%=request.getContextPath()%>" />

<aside id="leftSnb">
	<ul>
		<li><a href="${context}/book/Aside/BookInfoSearch.soso">통합검색</a></li>
		<li><a href="${context }/book/Aside/BookGroupSearch.soso">분류별검색</a></li>
		<li><a href="${context }/book/Aside/OverdueBookSearch.soso">연체도서검색</a></li>
		<li><a href="${context }/book/Aside/BookInfoAddForm.soso">책정보 입력</a></li>
	</ul>
</aside>