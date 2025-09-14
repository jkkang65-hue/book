package com.homepage.board.services;

import java.util.List;

import com.homepage.board.beans.BoardBean;

public interface BoardService {

	BoardBean boardWrite(BoardBean bean);
	boolean boardDelete(BoardBean bean);
	List<BoardBean> boardList();
	BoardBean boardContent(BoardBean bean);
}