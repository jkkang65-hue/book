<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>   
<c:set var="context" value="<%=request.getContextPath() %>" />    

<article id="statContent">
	
		<ul id="bookCategoryMenubar">
			<li data-categoryCode="0">전체</li>
			<%
			// TODO : 김기태 / 도서분야 가져오기
			%>
			<li data-categoryCode="010101" >수필</li>
		</ul>

		<p id="dateTimeControl">
			도서 순위를 가져올 달을 선택합니다.
			<input type="text" id="monthPicker" />
		</p>

		<table id="rankTab">
			<colgroup>
				<col width="50px" />
				<col width="400px" />
				<col width="200px" />
				<col width="150px" />
				<col width="120px" />
			</colgroup>					
			<thead>
				<tr>
					<th>순위</th>
					<th>책 제목</th>
					<th>저자</th>
					<th>출판사</th>
					<th>누적 대여 횟수</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="i" items="${rankList }">
					<tr>
						<td>${i.rank }</td>
						<td>${i.bookBean.bTitle }</td>
						<td>${i.bookBean.author }</td>
						<td>${i.bookBean.publisher }</td>
						<td>${i.rentCnt }</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<div style="text-align:right;">
			<ul id="ruleExplain">
				
				<li>
					<img src="${context }/images/stat/li_bullet.png" alt="li_bullet.png" width="15" />
					해당 달의 특정 도서 카테고리별 책 대여 순위를 나타냅니다.
				</li>
				<li>
					<img src="${context }/images/stat/li_bullet.png" alt="li_bullet.png" width="15" />
					순위는 최대 25위까지 보여줍니다.
				</li>
				
			</ul>
		</div>
		
</article><!-- statContent -->

<script src="http://ajax.googleapis.com/ajax/libs/jqueryui/1.11.3/jquery-ui.min.js"></script>
<script src="${context }/js/stat/jquery.mtz.monthpicker.js"></script>
<script src="${context }/js/stat/favBookByCat.js"></script>

<script type="text/javascript">

	
$(function(){
		
	viewController.context = '${context}';
	viewController.date = '${date}';
	viewController.categoryCode = '${categoryCode}';
	
	viewController.configStaticLayout();
	viewController.configMonthPicker();
	
});


</script>   
