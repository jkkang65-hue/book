package com.homepage.reservation.controllers;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.homepage.reservation.beans.ReservationBean;
import com.homepage.reservation.serviceImpl.ReservationServiceImpl;
import com.homepage.reservation.services.ReservationService;



/**
 * Servlet implementation class reservationControllerMine
 */
@WebServlet({"/result.soso","/del.soso","/reservation.soso"})
public class ReservationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 String memberId;
	 String pass;
	 HttpSession session;
	 ReservationService service = ReservationServiceImpl.getInstance();
	 

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  switch (request.getServletPath()) {
		  case "/reservation.soso" : showReservationSeat(request, response); break;
		  case "/result.soso" : goResult(request, response); break;
		  case "/del.soso" : goDel(request, response); break;
		  default:
			   System.out.println("페이지 없음");
			   break;
		  }
	}
	private void showReservationSeat(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<ReservationBean> list = service.getTodaySeatList();
		request.setAttribute("seatList", list);
		
		
		System.out.println("좌석번호\t예약여부");
		for(ReservationBean bean : list){
			System.out.println(bean.getSeatNo() + "\t" + bean.getReserved());
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/views/reservation/reservationSeatForm.jsp");
		dispatcher.forward(request, response);
	}
	private void goResult(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  ReservationBean bean = new ReservationBean();
	  memberId = request.getParameter("memberId");
	  pass = request.getParameter("pass");
	  session = request.getSession(); // 아이디 갖고 오는거..?
	  bean.setId(memberId);
	  bean.setSeatNo(request.getParameter("seatNo"));
	  bean.setrDate(request.getParameter("wanted"));
	  
	  service.reserve(bean);
	  List<ReservationBean> list = service.getMyResInfo(memberId);
	  
	  /*time = request.getParameter("time");*/
	  request.setAttribute("memberId", memberId);
	  request.setAttribute("list", list);
	  System.out.println("list size : " + list.size());
	  /*request.setAttribute("time", time);*/
	  RequestDispatcher dispatcher = request.getRequestDispatcher("/views/reservation/resultForm.jsp");
	  dispatcher.forward(request, response);
	
	}
	
	 private void goDel(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  ReservationBean bean = new ReservationBean();
	  String[] aa = request.getParameterValues("resNo");

	  service.deleteReservationInfo(aa);
	  RequestDispatcher dispatcher = request.getRequestDispatcher("/reservation.soso");
	  dispatcher.forward(request, response);
	 }
}
