var viewController = {
	
	selectedTabIdx : 0,
	context : '',
	ageGrp : '',
	date : '',
	
		
	configStaticLayout : function(){
		$mainDivs = $('#statContent, #dateTimeControl, #ageGroupTabs, #chartContainerWrapper, #rankTab, #ruleExplain');
		$mainDivs.addClass('centerPosition');
		
		
		
		$('#ageGroupTabs').css('list-style-type', 'none');
		
		$ageGroupTabMenus = $('#ageGroupTabs li');
		$ageGroupTabMenus.css({
			'display':'inline-block',
			'font-size':'22pt',
			'font-family':'dotum',
			'border':'1px solid black',
			'background-color':'#C4B68F',
			'padding':'3px 10px',
			'margin-right':'-3.5px',
			'color':'#fff',
			'vertical-align':'bottom'
		});
		
		$ageGroupTabMenus.eq(this.selectedTabIdx).css({
			'background-color':'#FAECC5',
			'padding':'10px',
			'color':'#000',
			'border':'2px solid black'
		});
		
		
		$ageGroupTabMenus.mouseover(
				{selectedTabIdx:this.selectedTabIdx},
				
				function(event){
					if($(this).index('#ageGroupTabs li') == event.data.selectedTabIdx)
						return;
					
					$(this).css({
						'background-color':'#FAECC5',
						'padding':'10px',
						'border':'2px solid black',
						'cursor':'pointer'
					});
				}
		);
		
		$ageGroupTabMenus.mouseout(
				{selectedTabIdx:this.selectedTabIdx},
				
				function(event){
					console.log(event.data.selectedTabIdx);
					if($(this).index('#ageGroupTabs li') == event.data.selectedTabIdx)
						return;
					
					$(this).css({
						'background-color':'#C4B68F',
						'padding':'3px 10px',
						'border':'1px solid black',
						'cursor':'initial'
					});
				}
		);
		
		
		$ageGroupTabMenus.click(
				{context:this.context, date:this.date},
				function(event){
					location.href= event.data.context + '/stat/favBookByAge.soso?ageGrp=' + $(this).attr('data-ageGroup') + '&date=' + event.data.date;
				}
				
		);
		
		$rankTab = $('#rankTab');
		$rankTab.find('th').css({
			'border':'1px solid black',
			'font-size':'14pt',
			'font-weight':'bold'
		});
		
		$rankTab.find('th').each(function(){
			$(this).on({
				'mouseover':function(){
					$(this).css('color', 'orange');
				},
				'mouseout':function(){
					$(this).css('color', 'black');
				}
			});
		});
		
		
		$rankTab.children('tbody').find('tr:odd').css({'background-color':'#ABABAB'});
		$rankTab.children('tbody').find('tr:even').css({'background-color':'#BDBDBD'});
		
		$rankTab.children('tbody').find('tr').hover(
				function(){
					$(this).css('cursor', 'pointer');
				}, function(){
					$(this).css('cursor', 'initial');
				}
		);
		
		$rankTab.children('tbody').find('tr').find('td').css('font-size', '14pt');
		
		
		$rankTab.children('tbody').find('tr').each(function(){
			
			$(this).on({
				
				'mouseover':function(){
					// $(this).css('background-color', '#B2AC78');
					$(this).css('border', '2px solid black');
					$(this).find('td').css({
						'font-size':'22pt',
						'font-weight':'bold',
						'color':'#F6F6F6',
					});
				},
				
				'mouseout':function(handler){
					$(this).css('border', '0');
					
					/*
					 * var idx = $(handler.target).parent().index('#rankTab tbody tr');
					 * if(idx % 2 != 0)
					 * $(handler.target).parent().css('background-color',
					 * '#ABABAB'); else
					 * $(handler.target).parent().css('background-color',
					 * '#BDBDBD');
					 */
					
					$(this).find('td').css({
						'font-size':'14pt',
						'font-weight':'normal',
						'color':'black'
					});
				},
				
				'click' : function(){
					// TODO : 진선이형 북 디테일 서비스 완료되면 여기 수정
					alert('asdasd');
				}
			});
		});
		
		$('#ruleExplain').css('list-style-type', 'none');
		$('#ruleExplain').find('li').css({
			'font-size':'14pt',
			'margin-bottom':'10px',
			'line-height':'17pt'
		});
	},	
	
	configMonthPicker : function(){
		$('#monthPicker').monthpicker(
				{
					pattern: 'yyyy-mm', 
				    selectedYear: 2015,
				    startYear: 2015,
				    finalYear: 2020,
				    openOnFocus: true,
				    monthNames : ['1월', '2월', '3월', '4월', '5월', '6월', '7월', '8월', '9월', '10월', '11월', '12월']
			    }
			);
		
		$('#monthPicker').on(
			'monthpicker-click-month', 
			{context:this.context, ageGrp:this.ageGrp}, 
			function (event) {
				location.href= event.data.context + '/stat/favBookByAge.soso?ageGrp=' + event.data.ageGrp + '&date=' + $(this).val();
			}
		);
		
		
			
	},
	
	setSelectedTab : function(tabIdx){
		
		
	},
	
};


























var chartDrawer = {

		drawPie : function(containerSelector, chartTitle, chartData) {
			
			$(containerSelector).highcharts(
							{
								chart : {
									plotBackgroundColor : null,
									plotBorderWidth : null,
									plotShadow : false
								},
								title : {
									text : chartTitle
								},
								tooltip : {
									pointFormat : '{series.name}: <b>{point.percentage:.1f}%</b>'
								},
								plotOptions : {
									pie : {
										allowPointSelect : true,
										cursor : 'pointer',
										dataLabels : {
											enabled : true,
											format : '<b>{point.name}</b>: {point.percentage:.1f} %',
											style : {
												color : (Highcharts.theme && Highcharts.theme.contrastTextColor)
														|| 'black'
											}
										}
									}
								},
								series : [ {
									type : 'pie',
									name : '책 대여 비율',
									data : chartData
								} ]
							});

			var chartObj = $(containerSelector).highcharts();
			return chartObj;

		},

		drawChart : function(containerSelector, chartTitle, xCategories, chartData) {
			$(containerSelector).highcharts({
				title : {
					text : chartTitle,
					x : -20
				// center
				},
				/*
				 * subtitle: { text: 'Source: WorldClimate.com', x: -20 },
				 */
				xAxis : {
					title : '일(day)',
					categories : xCategories
				/*
				 * ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep',
				 * 'Oct', 'Nov', 'Dec']
				 */

				},
				yAxis : {
					title : {
						text : '' // y축 제목 표시 안함
					},
					plotLines : [ {
						value : 0,
						width : 1,
						color : '#808080'
					} ]
				},
				tooltip : {
					valueSuffix : '°C'
				},
				legend : {
					layout : 'vertical',
					align : 'right',
					verticalAlign : 'middle',
					borderWidth : 0
				},

				series : chartData

			/*
			 * [{ name: 'Tokyo', data: [7.0, 6.9, 9.5, 14.5, 18.2, 21.5, 25.2, 26.5,
			 * 23.3, 18.3, 13.9, 9.6] }, { name: 'New York', data: [-0.2, 0.8, 5.7,
			 * 11.3, 17.0, 22.0, 24.8, 24.1, 20.1, 14.1, 8.6, 2.5] }, { name:
			 * 'Berlin', data: [-0.9, 0.6, 3.5, 8.4, 13.5, 17.0, 18.6, 17.9, 14.3,
			 * 9.0, 3.9, 1.0] }, { name: 'London', data: [3.9, 4.2, 5.7, 8.5, 11.9,
			 * 15.2, 17.0, 16.6, 14.2, 10.3, 6.6, 4.8] }]
			 */
			});
		}
	};

