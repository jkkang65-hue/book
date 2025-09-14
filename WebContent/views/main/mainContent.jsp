<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>
<script src="//ajax.googleapis.com/ajax/libs/jquery/1.10.2/jquery.min.js"></script>
<style>@IMPORT url("${context}/css/common.css");</style>


<div id="wrap" class="clear">
		 <div id="mainPage">
			<br /><br /><br />
				<table class="tabMain">
					<tr class="tabBorder" style="height: 50px">
						<td>베스트</td>
					</tr>
					<tr class="tabBorder">
						<td class="tabBorder centTd">내용</td>
					</tr>
				</table>
				<br /><br /><br /><br />
				<table class="tabMain" style="center">
					<tr class="tabBorder" style="height: 50px">
						<td class="tabBorder">신간</td>
					</tr>
					<tr class="tabBorder">
						<td class="centTd tabBorder">내용</td>
					</tr>
				</table>
				<br /><br />
				
				<table class="tabMain" style="align: center">
					<tr class="tabBorder" style="height: 50px">
						<td class="tabBorder"><a href="#">공지</a></td>
						<td class="tabBorder"><a href="#">자유</a></td>
					</tr>
					<tr class="tabBorder">
						<td class="tabBorder" colspan="2"><jsp:include page="../board/boardList.jsp" /></td>
					</tr>
				</table>
				<br /><br />
			</div> 
</div>


