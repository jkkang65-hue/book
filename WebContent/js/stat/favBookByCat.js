
var viewController = {
		
		context : '',
		categoryCode : '',
		date : '',
		
		configStaticLayout : function(){
			
			$mainDivs = $('#statContent, #dateTimeControl, #ageGroupTabs, #chartContainerWrapper, #rankTab, #ruleExplain');
			$mainDivs.addClass('centerPosition');
			
			$bookCategoryMenus = $('#bookCategoryMenubar li');
			
			$bookCategoryMenus.css({
				'display':'inline-block',
				'padding':'10px',
				'margin':'0',
				'border':'3px solid #EAEAEA',
				'border-collapse':'collapse'
			});
			
			$bookCategoryMenus.siblings('li[data-categoryCode="' + this.categoryCode + '"]').css({
				'color':'#FFBB00',
				'font-weight':'bold'
			});
			
			$bookCategoryMenus.mouseover(
					{selectedCategoryCode:this.categoryCode},
					
					function(event){

						if($(this).attr('data-categoryCode') == event.data.selectedCategoryCode)
							return;
						
						$(this).css({
							'cursor':'pointer',
							'background-color':'#FAECC5',
							'font-weight':'bold'
						});
					}
			);
			
			$bookCategoryMenus.mouseout(
					{selectedCategoryCode:this.categoryCode},
					
					function(event){

						if($(this).attr('data-categoryCode') == event.data.selectedCategoryCode)
							return;
						
						$(this).css({
							'cursor':'initial',
							'background-color':'#FFF',
							'font-weight':'normal'
						});
					}
			);
			
			$bookCategoryMenus.click(
					{context:this.context, date:this.date},
					
					function(event){
						location.href= event.data.context + '/stat/favBookByCat.soso?categoryCode=' + $(this).attr('data-categoryCode') + '&date=' + event.data.date;
					}
			);
			
			$('#dateTimeControl').css({
				'margin-bottom':'30px'
			});
			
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
		
		configMonthPicker: function(){
			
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
				{context:this.context, categoryCode:this.categoryCode}, 
				function (event) {
					location.href= event.data.context + '/stat/favBookByCat.soso?categoryCode=' + event.data.categoryCode + '&date=' + $(this).val();
				}
			);
		},
		
};


