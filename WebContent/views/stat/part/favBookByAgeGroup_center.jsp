<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>     
<c:set var="context" value="<%=request.getContextPath() %>" />   



<!-- HighCharts -->
<script src="http://code.highcharts.com/highcharts.js"></script>    


<!-- monthPicker에서 쓰이나 봄 -->
<link rel="stylesheet" href="http://ajax.googleapis.com/ajax/libs/jqueryui/1.11.3/themes/smoothness/jquery-ui.css">
    
<article id="statContent">
			
		<p id="dateTimeControl">
			도서 순위를 가져올 달을 선택합니다.
			<input type="text" id="monthPicker" />
		</p>
	
		<ul id="ageGroupTabs">
			<li data-ageGroup="all">전체</li>
			<li data-ageGroup="10">10대</li>
			<li data-ageGroup="20">20대</li>
			<li data-ageGroup="30">30대</li>
			<li data-ageGroup="40">40대</li>
			<li data-ageGroup="50">50대</li>
			<li data-ageGroup="60">60대</li>
		</ul>
		
		<div id="chartContainerWrapper">
			<div class="highChartContainer"></div>
		</div>
		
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
					특정 달의 회원들의 나이대 별 누적 대여 횟수가 높은 상위 10권의 책들의 정보를 출력합니다.
				</li>
			</ul>
		</div>
</article>




<c:choose>
	<c:when test="${fn:length(rankList) ne 0}">
		<c:set var="scriptValues">
			/* 통계 출력 */
			var chartData = [
				<c:forEach var="i" items="${rankList}" varStatus="loop">
					['${i.bookBean.bTitle }', ${i.rentCntRatio }]
					<c:if test="${!loop.last}">,</c:if>
				</c:forEach>
	              ];
			
		 	var chartObj = chartDrawer.drawPie(
		 			'.highChartContainer', 
		 			'인기 있는 책 목록',
		 			chartData
		 	);
		 	//chartObj.setSize(1060, 500);
		</c:set>
	</c:when>

	<c:otherwise>
		<c:set var="scriptValues">
			$('.highChartContainer').text('통계 데이터가 없습니다.');
		</c:set>
	</c:otherwise>

			
</c:choose>

<script src="http://ajax.googleapis.com/ajax/libs/jqueryui/1.11.3/jquery-ui.min.js"></script>
<script src="${context }/js/stat/jquery.mtz.monthpicker.js"></script>
<script src="${context }/js/stat/favBookByAgeGroup.js"></script>

<script type="text/javascript">
	
	var tabIndex = 0;

	$(function(){
		
		switch('${ageGrp}'){

		case '10':
			tabIndex = 1;
			break;
		case '20':
			tabIndex = 2;
			break;
		case '30':
			tabIndex = 3;
			break;
		case '40':
			tabIndex = 4;
			break;
		case '50':
			tabIndex = 5;
			break;
		case '60':
			tabIndex = 6;
			break;
		default:
			tabIndex = 0;
			break;
	}
		
		viewController.context = '${context}';
		viewController.ageGrp = '${ageGrp}';
		viewController.date = '${date}';
		viewController.selectedTabIdx = tabIndex;
		
		viewController.configStaticLayout();
		viewController.configMonthPicker();
		
		${scriptValues}
		
	});
	
	
	
</script>
    