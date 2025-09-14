package com.homepage.member.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.homepage.member.beans.MemberBean;
import com.homepage.member.service.MemberService;
import com.homepage.member.serviceImpls.MemberServiceImpl;


@WebServlet({"/member/agree.soso","/member/loginForm.soso","/member/loginProc.soso",
	"/member/joinForm.soso","/member/searchIdForm.soso","/member/searchPassForm.soso","/member/join.soso"})
public class MeberController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
    String view;
    MemberBean bean = new MemberBean();
    HttpSession session;
	
	
	private MemberService service = MemberServiceImpl.getInstance();
	
	

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		        process(request, response);
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		process(request, response);
	}
	
	protected void process(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String path = request.getServletPath().substring(+1);
		String url = "";
		switch (path) {
		case "member/agree.soso":	url = "agree.jsp";	
		break;
		
		case "member/join.soso" : 
			joinService(request);
			url = "loginForm.jsp";
			break;
			
		case  "member/loginForm.soso" : 
			url = "loginForm.jsp";
			break;
			

		  case "member/loginProc.soso" :  
			  String id = request.getParameter("id");
	            String pass = request.getParameter("pass");
	            System.out.println("넘어온 ID"+id);
	            System.out.println("넘어온 PASS"+pass);
	            bean.setId(id);
	            bean.setPass(pass);
	            String msg = MemberServiceImpl.getInstance().login(bean);
	            System.out.println(msg);
	            if(msg.equals("환영합니다.")){
	            	HttpSession session = request.getSession();
	               session.setAttribute("loginId", id);
	               request.setAttribute("loginId", id);
	               
	               url = "loginProc.jsp";   
	               
	                break;
	            }else{
	                request.setAttribute("msg", msg);
	               
	                break;
	            } 
	        case "loginCheck": 
	        	session = request.getSession();
	        	String checkSession = (String) session.getAttribute("loginId");
	            boolean loginOk = (checkSession != null) ? true : false;
	            request.setAttribute("loginOk", loginOk);
	        	break;
	        case "logout" :
	        	session = request.getSession();
	        	session.invalidate();	
	        	break;
		
		case "member/joinForm.soso":	url = "joinForm.jsp";	
		break;
		case "member/searchIdForm.soso":	url = "searchIdForm.jsp";	
		break;
		case "member/searchPassForm.soso":	url = "searchPassForm.jsp";	
		break;
			
		default:
			break;
		}
			RequestDispatcher dispatcher
				= request.getRequestDispatcher("/views/member/"+url);
			dispatcher.forward(request, response);
	}
	
	private void joinService(HttpServletRequest request) {
		String id = request.getParameter("id");
		String pass = request.getParameter("pass");
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String sent = request.getParameter("sent");
		String phone = request.getParameter("phone");
		String gender = request.getParameter("gender");
		String birth = request.getParameter("birth");
		String address = request.getParameter("address");
		
		
		bean.setId(id);
		bean.setPass(pass);
		bean.setName(name);
		bean.setEmail(email);
		bean.setSent(sent);
		bean.setPhone(phone);
		bean.setGender(gender);
		bean.setBirth(birth);
		bean.setAddress(address);
		bean.setAdmin("0");
		
		service.addMember(bean);		
	}
}
