package com.homepage.book.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.homepage.book.beans.BookBean;
import com.homepage.book.dao.BookDAO;

//통합 검색 페이지에 대한 페이지



/**
 * Servlet implementation class BookInfoSearch
 */
@WebServlet("/book/bookInfoSearch.soso")
public class BookInfoSearchController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	List<BookBean> list = new ArrayList<BookBean>();
	Vector<BookBean> vector = new Vector<BookBean>();
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("일단 들어옴");
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		//목록을 검색 조건으로 걸르기전 모든 더미값 벡터에 넣기
		String search1 = request.getParameter("search1");//검색 분류 가져오기	
		System.out.println("검색분류 -> "+search1);
		switch (search1) {
		//
		
		case "serialNo":
						
			searchSerialNo(request, response, search1);
			break;
			
		case "bTitle":
			
			searchbTitle(request, response, search1);
			break;
			
		case "author":
						
			searchAuthor(request, response, search1);
			
			break;
		case "publisher":
			
			searchPublisher(request, response, search1);
			break;

		default:
			break;
		}
		
	}

	private void searchPublisher(HttpServletRequest request,
			HttpServletResponse response, 	String search1) throws ServletException,
			IOException {
		String search2= request.getParameter("search2");//검색 값 가져오기
		System.out.println("검색값 -> "+search2);
		
		BookDAO dao=BookDAO.getInstance();
		list=dao.getBPSearchList(search2);
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getbPicture()+list.get(i).getbTitle()+list.get(i).getAuthor()+list.get(i).getPublisher()+list.get(i).getSerialNo()+list.get(i).getPressDate()+list.get(i).getbKDCCode()+list.get(i).getRentCount());
		}
		
		request.setAttribute("list", list);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("/views/book/BookInfoSearchForm.jsp");
		dispatcher.forward(request, response);
		
	}


	private void searchAuthor(HttpServletRequest request,
			HttpServletResponse response, 	String search1) throws ServletException,
			IOException {
		
		String search2= request.getParameter("search2");//검색 값 가져오기
		System.out.println("검색값 -> "+search2);
		
		BookDAO dao=BookDAO.getInstance();
		list=dao.getBASearchList(search2);
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getbPicture()+list.get(i).getbTitle()+list.get(i).getAuthor()+list.get(i).getPublisher()+list.get(i).getSerialNo()+list.get(i).getPressDate()+list.get(i).getbKDCCode()+list.get(i).getRentCount());
		}
		
		request.setAttribute("list", list);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("/views/book/BookInfoSearchForm.jsp");
		dispatcher.forward(request, response);
		
	}


	private void searchbTitle(HttpServletRequest request,
			HttpServletResponse response, String search1) throws ServletException,
			IOException {
		
		String search2= request.getParameter("search2");//검색 값 가져오기
		System.out.println("검색값 -> "+search2);
		
		BookDAO dao=BookDAO.getInstance();
		list=dao.getBTSearchList(search2);
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getbPicture()+list.get(i).getbTitle()+list.get(i).getAuthor()+list.get(i).getPublisher()+list.get(i).getSerialNo()+list.get(i).getPressDate()+list.get(i).getbKDCCode()+list.get(i).getRentCount());
		}
		
		request.setAttribute("list", list);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("/views/book/BookInfoSearchForm.jsp");
		dispatcher.forward(request, response);
	}


	private void searchSerialNo(HttpServletRequest request,
			HttpServletResponse response, 	String search1) throws ServletException,
			IOException {
		
		String search2= request.getParameter("search2");//검색 값 가져오기
		System.out.println("검색값 -> "+search2);
		
		BookDAO dao=BookDAO.getInstance();
		list=dao.getBSSearchList(search2);
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i).getbPicture()+list.get(i).getbTitle()+list.get(i).getAuthor()+list.get(i).getPublisher()+list.get(i).getSerialNo()+list.get(i).getPressDate()+list.get(i).getbKDCCode()+list.get(i).getRentCount());
		}
		
		request.setAttribute("list", list);
		
		RequestDispatcher dispatcher=request.getRequestDispatcher("/views/book/BookInfoSearchForm.jsp");
		dispatcher.forward(request, response);
	}


}
