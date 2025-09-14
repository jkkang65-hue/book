<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<c:set var="context" value="<%=request.getContextPath() %>"></c:set>
<style>
	@IMPORT url("${context}/css/common.css");
</style>

<!-- wrap, wrapper 의미를 주어지는 클래스나 아이디는 body 바로 밑
	최상위 div에게 보통 주어진다. 문법적 의미는 없다. -->
<header id="top">
	<div id="login">
		<a href="${context}/member/agree.soso" style="font-size: 16px">회원가입</a> | <a href="${context}/views/member/loginForm.jsp" style="font-size: 16px">로그인</a> | <a href="#" style="font-size: 16px">사이트맵</a>
	</div>
	<%--
	<div class="clear"></div> 
	<nav id="topMenu">
		 <table id="noneT" align="center" style="width: 80%; height: 50px;">
			<tr>
				<td><a href="${context}/main.soso">HOME</a></td>
				<td><a href="${context}/book/Aside/BookInfoSearch.soso">자료검색</a></td>
				<td><a href="${context}/reservation.soso">신청/예약</a></td>
				<td><a href="${context}/board/list.soso">게시판</a></td>
				<td><a href="${context}/stat/favBookByAge.soso">통계</a></td>
			</tr>
		</table>
		
	</nav> --%>
	
</header>
<div style="background-color: #fcc">
<ul id="menu-bar" >
 <li class="active"><a href="${context}/main.soso">HOME</a></li>
 
 <li><a href="${context}/book/Aside/BookInfoSearch.soso">자료검색</a>
  <ul>
   <li><a href="${context}/book/Aside/BookInfoSearch.soso">통합검색</a></li>
   <li><a href="${context }/book/Aside/BookGroupSearch.soso">분류별검색</a></li>
   <li><a href="${context }/book/Aside/OverdueBookSearch.soso">연체도서검색</a></li>
   <li><a href="${context }/book/Aside/BookInfoAddForm.soso">책정보 입력</a></li>
  </ul>
 </li>
 <li><a href="${context}/reservation.soso">신청/예약</a>
  <ul>
   <li><a href="${context }/reservation.soso">예약</a></li>
   <li><a href="${context }/result.soso">예약확인</a></li>
  </ul>
 </li>
  <li><a href="${context}/board/list.soso">게시판</a>
  <ul>
   <li><a href="#">공지사항</a></li>
   <li><a href="${context }/board/list.soso">자유게시판</a></li>
  </ul>
 </li>
  <li><a href="${context}/stat/favBookByAge.soso">통계</a>
  <ul>
   <li><a href="${context }/stat/favBookByAge.soso">나이대별 통계</a></li>
   <li><a href="${context }/stat/favBookByCat.soso">분류별 통계</a></li>
  </ul>
 </li>
</ul>
<br /><br />
</div>

<div class="clear"></div>
<script type="text/javascript">
	$('#topMenu td').addClass('centT');
</script>
