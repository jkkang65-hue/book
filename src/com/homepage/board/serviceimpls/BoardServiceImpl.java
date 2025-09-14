package com.homepage.board.serviceimpls;

import java.util.List;

import com.homepage.board.beans.BoardBean;
import com.homepage.board.daos.BoardDaoImpl;
import com.homepage.board.services.BoardService;

public class BoardServiceImpl implements BoardService{
	
	private BoardDaoImpl dao = BoardDaoImpl.getInstance();
	
	private BoardServiceImpl() {
	}
	private static BoardServiceImpl impl = new BoardServiceImpl();
	public static BoardServiceImpl getConnection(){
		return impl;
	}
	@Override
	public BoardBean boardWrite(BoardBean bean) {
//		return (dao.boardWrite(bean) == 1)? true : false;
		dao.boardWrite(bean);
		return bean;
	}
	@Override
	public boolean boardDelete(BoardBean bean) {
		return (dao.boardDelete(bean) == 1)? true : false;
	}
	@Override
	public List<BoardBean> boardList() {
		List<BoardBean> list = dao.boardList();
		return list;
	}
	@Override
	public BoardBean boardContent(BoardBean bean) {
		BoardBean articleInfo = dao.boardContent(bean);
		return articleInfo;
	}
	
}