package com.homepage.board.controllers;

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

@WebServlet({"/board/writeForm.soso", "/board/write.soso", "/board/delete.soso", "/board/modify.soso", "/board/list.soso", "/board/content.soso"})
public class BoardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	// 개발자가 싱글톤패턴을 계속해서 사용하기 위해서 전역변수로 만듦.
	private BoardService service = BoardServiceImpl.getConnection();
//	private BoardBean bean = new BoardBean();
	
	RequestDispatcher dispatcher = null;
	
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	String path = request.getServletPath();
	System.out.println(path);
	
	switch (path) {
	case "/board/writeForm.soso":
		boardWriteForm(request, response);break;
	case "/board/write.soso":
		boardWrite(request, response);break;
	case "/board/delete.soso":
		boardDelete(request, response);break;
	case "/board/modify.soso":
		boardModify(request, response);break;
	case "/board/list.soso":
		boardList(request, response);break;
	case "/board/content.soso":
		boardContent(request, response);break;
	default :
		System.out.println("가상 경로 찾을 수 없음."); break;
	}
}

private void boardWriteForm(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
	dispatcher = request.getRequestDispatcher("/views/board/boardWrite.jsp");
	dispatcher.forward(request, response);
}

private void boardContent(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
	BoardBean bean = new BoardBean();
	
	String seqArticle = request.getParameter("seqArticle");
	bean.setSeqArticle(seqArticle);
	System.out.println("controller에서 bean.getSeqArticle : " + bean.getSeqArticle());
	
	BoardBean articleInfo = service.boardContent(bean);
	request.setAttribute("articleInfo", articleInfo);
	
	dispatcher = request.getRequestDispatcher("/views/board/boardContent.jsp");
	dispatcher.forward(request, response);
}

private void boardList(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
	BoardBean bean = new BoardBean();
	
	// DB에서 글목록을 가져온다
	List<BoardBean> list = service.boardList();
	System.out.println(list.size());
	
	// 가져온 글 목록을 request에 저장하고 이후에 jsp에서 가져온다.
	request.setAttribute("list", list);

	System.out.println("list size : " + list.size());
	
	// 결과 페이지로 이동
	dispatcher = request.getRequestDispatcher("/views/board/boardList.jsp");
	dispatcher.forward(request, response);
}

private void boardModify(HttpServletRequest request, HttpServletResponse response) {
}

private void boardDelete(HttpServletRequest request, HttpServletResponse response) {
	BoardBean bean = new BoardBean();
	request.getAttribute(bean.getSeqArticle());
	System.out.println(bean.getSeqArticle());
//	System.out.println(request.getAttribute(seqArticle));
}

private void boardWrite(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
	BoardBean bean = new BoardBean();
	String boardCateNum = request.getParameter("boardCateNum");
	String category = request.getParameter("category");
	String id = request.getParameter("id");
	String readCount = request.getParameter("readCount");
	String title = request.getParameter("title");
	String content = request.getParameter("content");
	String fileSrc = request.getParameter("fileSrc");
	
//	JSP에서 값이 제대로 넘어왔는지 확인
	System.out.println("boardCateNum : " + boardCateNum);
	System.out.println("category : " + category);
	System.out.println("id : " + id);
	System.out.println("readCount : " + readCount);
	System.out.println("title : " + title);
	System.out.println("content : " + content);
	System.out.println("fileSrc : " + fileSrc);
	
	bean.setBoardCateNum(boardCateNum);
	bean.setCategory(category);
	bean.setId(id);
	bean.setReadCount(readCount);
	bean.setTitle(title);
	bean.setContent(content);
	bean.setFileSrc(fileSrc);
	
//	request.setAttribute("seqArticle"); // dao에서 시퀀스 가져와서 jsp로 보내는 법 좀...
	
	BoardBean articleInfo = service.boardContent(bean);
	request.setAttribute("articleInfo", articleInfo);
	
/*
	request.setAttribute("boardCateNum", bean.getBoardCateNum());
//	System.out.println("bean : "+bean.getBoardCateNum());
	request.setAttribute("category", bean.getCategory());
	request.setAttribute("id", bean.getId());
	request.setAttribute("readCount", bean.getReadCount());
	request.setAttribute("title", bean.getReadCount());
	request.setAttribute("content", bean.getContent());
	request.setAttribute("fileSrc", bean.getFileSrc());
*/	
	
	dispatcher = request.getRequestDispatcher("/views/board/boardContent.jsp");
	dispatcher.forward(request, response);

/*	======================================================
	/*
	boolean success = service.boardWrite(bean); // boolean에서 리턴타입 BoardBean으로 변경 
												// 사용하려면 새 메소드 만들어서 boardWrite에서 호출해야할 듯. ==> 자바스크립트 몰라서 사용못함.
	
	// 결과 메시지를 request 에 저장하고 jsp에서 출력해준다.
	if(success){
		request.setAttribute("msg", "새로운 글이 등록되었습니다."); // msg를 자바스크립트로 팝업으로 띄우고싶음. 
		System.out.println("등록성공");
		dispatcher = request.getRequestDispatcher("/views/board/boardContent.jsp");
		dispatcher.forward(request, response);
		}
	else{
		request.setAttribute("msg", "글 등록이 실패하였습니다.");
		System.out.println("등록실패");
		dispatcher = request.getRequestDispatcher("/views/board/boardList.jsp");
		dispatcher.forward(request, response);
		}
	
====================================================== */
	
	}
}