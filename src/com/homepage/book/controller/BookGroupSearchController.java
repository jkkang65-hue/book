package com.homepage.book.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.homepage.book.beans.BookBean;
import com.homepage.book.dao.BookDAO;





/**
 * Servlet implementation class BookGroupSearchController
 */
@WebServlet("/book/BookGroupSearch.soso")
public class BookGroupSearchController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("일단 들어옴");
		req.setCharacterEncoding("UTF-8");
		
		String bGroup=req.getParameter("1차분류")+"/"+req.getParameter("2차분류")+"/"+req.getParameter("3차분류");
		BookDAO dao=BookDAO.getInstance();
		
		List<BookBean> list = new ArrayList<BookBean>();
		list=dao.getBGSearchList(bGroup);
		
		req.setAttribute("list", list);
		
		RequestDispatcher dispatcher = req.getRequestDispatcher("/views/book/BookGroupSearch.jsp");
		dispatcher.forward(req, resp);
	}
	
	
}
