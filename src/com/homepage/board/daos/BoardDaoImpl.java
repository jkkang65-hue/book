package com.homepage.board.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.homepage.board.beans.BoardBean;
import com.homepage.util.DBmanager;

public class BoardDaoImpl {
	Connection con;
	PreparedStatement ps;
	ResultSet rs;
	String url, user, pass;
	BoardBean bean = new BoardBean();

	private BoardDaoImpl() {
		con = DBmanager.getConnection();
	}
	static private BoardDaoImpl impl = new BoardDaoImpl();
	public static BoardDaoImpl getInstance() {
		return impl;
	}
//	===================================================싱글톤 패턴
	
	public int boardWrite(BoardBean bean){
		String sql = "insert into article(SEQ_ARTICLE, ID,TITLE,CONTENT,CATEGORY,READ_COUNT,FILE_SRC,BOARD_CATE_NUM)"
				   + "values(SEQ_ARTICLE.nextval,?,?,?,?,?,?,?)";
		
		int fetched = 0;
		
		try{
			ps = con.prepareStatement(sql);
//			ps.setString(1, bean.getSeqArticle());
			ps.setString(1, bean.getId());
			ps.setString(2, bean.getTitle());
			ps.setString(3, bean.getContent());
			ps.setString(4, bean.getCategory());
			ps.setString(5, bean.getReadCount());
			ps.setString(6, bean.getFileSrc());
			ps.setString(7, bean.getBoardCateNum());
			
			fetched = ps.executeUpdate();
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return fetched;
	}

	public int boardDelete(BoardBean bean2) {
		int fetched = 0;
		String sql = "delete from article where id = ?";
		
		try {
			ps = con.prepareStatement(sql);
			ps.setString(1, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fetched;
	}

	public List<BoardBean> boardList(){
		List<BoardBean> list = null;

		try {
			String sql = "select SEQ_ARTICLE, ID,TITLE,CONTENT,POSTING_DATE,CATEGORY,READ_COUNT,FILE_SRC,BOARD_CATE_NUM from article";
			ps = con.prepareStatement(sql);
			rs = ps.executeQuery();
			list = makeArray(rs);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}
	
	protected List<BoardBean> makeArray(ResultSet rs) {
		List<BoardBean> list = new ArrayList<BoardBean>();
		
		try{
			while (rs.next()) {
				BoardBean boardBean = new BoardBean();
				// 다 필요하진 않지만 추가 사항이 있을 수도 있으므로.
				boardBean.setSeqArticle(rs.getString(1));
				boardBean.setId(rs.getString(2));
				boardBean.setTitle(rs.getString(3));
				boardBean.setContent(rs.getString(4));
				boardBean.setPostingDate(rs.getString(5));
				boardBean.setCategory(rs.getString(6));
				boardBean.setReadCount(rs.getString(7));
				boardBean.setFileSrc(rs.getString(8));
				boardBean.setBoardCateNum(rs.getString(9));
				list.add(boardBean);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}

	public BoardBean boardContent(BoardBean bean) {
		
		//System.out.println("BoardDao에서 getSeqArticle : " + bean.getSeqArticle());
		try {
			String sql = "select seq_article, id, title, content, to_char(posting_date, 'yyyy-mm-dd') reg_date, category, read_count, file_src, board_cate_num  from article where seq_article = ?";
			ps = con.prepareStatement(sql);
			ps.setInt(1, Integer.parseInt(bean.getSeqArticle()));
			System.out.println("Dao의 boardContent에서 bean.getSeqArticle() : "+bean.getSeqArticle());
			rs = ps.executeQuery();
			
			if(rs.next()){
				BoardBean articleInfo = new BoardBean();
				articleInfo.setSeqArticle(rs.getString("seq_article"));
				articleInfo.setId(rs.getString("id"));
				articleInfo.setTitle(rs.getString("title"));
				articleInfo.setContent(rs.getString("content"));
				articleInfo.setPostingDate(rs.getString("reg_date"));
				articleInfo.setCategory(rs.getString("category"));
				articleInfo.setReadCount(rs.getString("read_count"));
				articleInfo.setFileSrc(rs.getString("file_src"));
				articleInfo.setBoardCateNum(rs.getString("board_cate_num"));
				return articleInfo;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}
}
