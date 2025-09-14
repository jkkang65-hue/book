/*
  Date : 2015-06-22
  Author : 정민규
  Story : 메인 페이지 이동
 */

package com.homepage.main.controllers;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.homepage.board.beans.BoardBean;
import com.homepage.board.serviceimpls.BoardServiceImpl;
import com.homepage.board.services.BoardService;

/**
 * Servlet implementation class MainController
 */
@WebServlet("/main.soso")
public class MainController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BoardService service = BoardServiceImpl.getConnection();
		BoardBean bean = new BoardBean();
		
		// DB에서 글목록을 가져온다
		List<BoardBean> list = service.boardList();
		System.out.println(list.size());
		
		// 가져온 글 목록을 request에 저장하고 이후에 jsp에서 가져온다.
		request.setAttribute("list", list);

		System.out.println("list size : " + list.size());
		
		RequestDispatcher dispatcherMain = request.getRequestDispatcher("/views/main/mainPage.jsp");
		dispatcherMain.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

}
