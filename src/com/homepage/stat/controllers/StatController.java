package com.homepage.stat.controllers;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.homepage.stat.beans.StatBean;
import com.homepage.stat.serviceImpls.StatServiceImpl;
import com.homepage.stat.services.StatService;

/**
 * 
 * @author 김기태(musicovery12@naver.com)
 * @date 2015-07-01
 * @story 통계 자료를 가공하고 JSP 페이지에 렌더링하기 위한 컨트롤러
 * 			- 방문자 집계 서비스 제거 
 *
 */


@WebServlet({ "/stat/favBookByAge.soso", "/stat/favBookByCat.soso"})
public class StatController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private StatService service = StatServiceImpl.getInstance();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String forwardUrl = null;
		
		switch(request.getServletPath()){
			case "/stat/favBookByAge.soso":
				forwardUrl = favBookByAgeService(request);
				break;
			case "/stat/favBookByCat.soso":
				forwardUrl = favBookByCatService(request);	
				break;
			default:
				throw new RuntimeException();
		}
		
		forwardUrl = "/views/stat/" + forwardUrl;
		RequestDispatcher dispatcher = request.getRequestDispatcher(forwardUrl);
		dispatcher.forward(request, response);
	}

	private String favBookByCatService(HttpServletRequest request) {
		String category = request.getParameter("categoryCode");
		String paramDate = request.getParameter("date");
		
		if(category == null)
			category = "0";
		
		String requestAttrCategory = category;
		request.setAttribute("categoryCode", requestAttrCategory);
		
		Date date = null;
		
		if(paramDate == null){
			date = getDefaultDate();
		}else{
			paramDate += "-01";
			try{
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				date = dateFormat.parse(paramDate);
			}catch(ParseException e){
				date = getDefaultDate();
			}
		}
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
		request.setAttribute("date", dateFormat.format(date));
		
		List<StatBean> list = service.getFavBookByCat(category, date);
		request.setAttribute("rankList", list);
		
		
//		System.out.println("SIZE : " + list.size());
		
		return "favBookByCat.jsp";
	}

	private String favBookByAgeService(HttpServletRequest request) {
		String ageGrp = request.getParameter("ageGrp");
		String paramDate = request.getParameter("date");
		
		Date date = null;
		
		if(ageGrp == null)
			ageGrp = "ALL";
		
		ageGrp = ageGrp.toUpperCase();
		
		
		request.setAttribute("ageGrp", ageGrp);
		
		if(paramDate == null){
			date = getDefaultDate();
		}else{
			try{
				paramDate += "-01";
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				date = dateFormat.parse(paramDate);
			}catch(ParseException e){
				// 문제 발생하면 그냥 전월 꺼 순위를 돌려주는 것으로...
				date = getDefaultDate();
			}
		}
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
		request.setAttribute("date", dateFormat.format(date));
		
		List<StatBean> list = service.getFavBookByAgeGroup(ageGrp, date);
		request.setAttribute("rankList", list);
		
//		System.out.println("SIZE : " + list.size());
		
		return "favBookByAgeGroup.jsp";
	}
	
	private Date getDefaultDate(){
		Calendar calendar = Calendar.getInstance();
		
		// 전월 대여순위 반환을 위해 날짜를 1달 전으로 맞춤
		// calendar.set(Calendar.MONTH, calendar.get(Calendar.MONTH) - 1);
		calendar.set(Calendar.MONTH, calendar.get(Calendar.MONTH));
		calendar.set(Calendar.DATE, 1);
		
		return calendar.getTime();
	}

}
