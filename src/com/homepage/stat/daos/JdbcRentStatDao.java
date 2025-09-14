package com.homepage.stat.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.homepage.book.beans.BookBean;
import com.homepage.stat.beans.StatBean;
import com.homepage.util.DBmanager;

/**
 * 
 * @author 김기태(musicovery12@naver.com)
 * @date 2015-07-01
 * @story JDBC를 이용하여 통계 데이터를 조회하여 결과값들을 반환하는 클래스(DAO)
 */

public class JdbcRentStatDao {

	private Connection conn = null;
	private PreparedStatement pstmt = null;
	private ResultSet rs = null;
	

	// 싱글톤 패턴
	private static JdbcRentStatDao dao = new JdbcRentStatDao();

	private JdbcRentStatDao() {
		conn = DBmanager.getConnection();
	}

	public static JdbcRentStatDao getInstance() {
		return dao;
	}

	// 책 카테고리별 대여 순위(1~25위)
	// statRentByCat은 특정 카테고리를 뜻하며, date는 특정 달을 지정하기 위해 쓰인다.
	// statRentByCat은 서비스계층에서 적절히 변환되어 가져온다.
	public List<StatBean> getRentStatByCat(String bookCategoryCode, Date date) {

		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String strDate = dateFormat.format(date);

		List<StatBean> list = new ArrayList<StatBean>();

		StringBuffer sql = new StringBuffer();
		sql.append("select ");
		sql.append("stat.stat_no, b_grp.book_group_value, data.rank, book.book_title, book.author, book.publisher, data.rent_cnt ");
		sql.append("from ");
		sql.append("rent_stat stat ");
		sql.append("join rent_stat_by_cat data on stat.stat_no = data.stat_no ");
		sql.append("join book on book.book_serial_no = data.book_serial_no ");
		sql.append("join book_group b_grp on b_grp.book_group_code = book.book_group_code ");
		sql.append("where ");
		sql.append("trunc(stat.reg_date, 'MM') = trunc(to_date(?, 'yyyy-mm-dd'), 'MM') ");

		// 동적 쿼리 추가
		if (bookCategoryCode.equals("0"))
			sql.append("and data.cat_all = 'YES' ");
		else {
			sql.append("and data.cat_all = 'NO' ");
			sql.append("and b_grp.book_group_code = ? ");
		}

		sql.append("order by ");
		sql.append("3 asc");

		try {
			pstmt = conn.prepareStatement(sql.toString());
			pstmt.setString(1, strDate);

			if (!bookCategoryCode.equals("0"))
				pstmt.setString(2, bookCategoryCode);

//			System.out.println("strDate : " + strDate);
//			System.out.println("bookCategoryCode : " + bookCategoryCode);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				StatBean statBean = new StatBean();
				BookBean bookBean = new BookBean();

				statBean.setStatNo(rs.getString("stat_no"));
				bookBean.setbGroup(rs.getString("book_group_value"));
				statBean.setRank(rs.getString("rank"));
				bookBean.setbTitle(rs.getString("book_title"));
				bookBean.setAuthor(rs.getString("author"));
				bookBean.setPublisher(rs.getString("publisher"));
				statBean.setRentCnt(rs.getString("rent_cnt"));

				statBean.setBookBean(bookBean);
				list.add(statBean);
			}

			return list;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

	public List<StatBean> getRentStatByAgeGroup(String ageGrp, Date date) {

		// date를 문자열로 변환하여 바인드합니다.
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String strDate = dateFormat.format(date);

		List<StatBean> list = new ArrayList<StatBean>();

		// DB 쿼리문
		String sql = 
				"select "
					+ "stat.stat_no, data.rank, book.book_title, book.author, book.publisher, data.rent_cnt "
				+ "from " 
					+ "rent_stat stat " 
					+ "join rent_stat_by_age data on stat.stat_no = data.stat_no "
					+ "join book on book.book_serial_no = data.book_serial_no " 
				+ "where "
					+ "trunc(stat.reg_date, 'MM') = trunc(to_date(?, 'yyyy-mm-dd'), 'MM') " + "and data.age_grp = ? "
				+ "order by " 
					+ "2 asc";

		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, strDate);
			pstmt.setString(2, ageGrp);

//			System.out.println("strDate : " + strDate);
//			System.out.println("ageGrp : " + ageGrp);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				StatBean statBean = new StatBean();
				BookBean bookBean = new BookBean();

				statBean.setStatNo(rs.getString("stat_no"));
				statBean.setRank(rs.getString("rank"));
				bookBean.setbTitle(rs.getString("book_title"));
				bookBean.setAuthor(rs.getString("author"));
				bookBean.setPublisher(rs.getString("publisher"));
				statBean.setRentCnt(rs.getString("rent_cnt"));

				statBean.setBookBean(bookBean);
				list.add(statBean);
			}

			return list;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
}
