package com.homepage.reservation.daos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.homepage.reservation.beans.ReservationBean;
import com.homepage.util.DBmanager;

public class ReservationDAO {
	private Connection conn = null;
	private PreparedStatement pstmt = null;
	private ResultSet rs = null;
	
	private ReservationDAO() {  // conn 초기화
		conn = DBmanager.getConnection();
	}
	
	private static ReservationDAO dao = new ReservationDAO();
	public static ReservationDAO getInstance(){
		return dao;
	}
	

	public void reserve(ReservationBean bean) { // 예약 추가
		String reservationNum = getReservationNum();
		String sql = null;
		
		try {
			
			sql = "insert into reservation(RES_NO,SEAT_NO,ID,R_DATE) values(?,?,?,?)";

			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, reservationNum);
			pstmt.setString(2, bean.getSeatNo());
			pstmt.setString(3, bean.getId());
			pstmt.setString(4, bean.getrDate());
			
			pstmt.executeUpdate(); // int 로 리턴(1건에 대한 것)
			
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}




	private String getReservationNum() { // 가장 마지막 예약 번호를 생성
		String sql = null;
		String recentNum = null;
		try {
			
			sql = "select res_no from reservation where rownum = 1 order by 1 desc";
			
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			if(rs.next()){
				recentNum = rs.getString(1); // 첫번째 칼럼번호(인덱스값이 아님) 또는 칼럼명
			}
			recentNum = getReservationNum(recentNum);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return recentNum;
	}
	
	public void deleteReservation(String[] resNoArr) {  // 예약 취소(예약 정보 삭제)
		String sql = null;
		
		try {
			
			sql = "delete from reservation where res_no=?";
			
			pstmt = conn.prepareStatement(sql);
			if(resNoArr != null){
				for (int i = 0; i < resNoArr.length; i++) {
					pstmt.setString(1, resNoArr[i]);
					pstmt.addBatch(); // 값을 모아둠?
				}
				pstmt.executeBatch(); // 일괄전송
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private String getReservationNum(String recentNum) {  // 예약번호 증가
		String code = recentNum.substring(0,2); // AA0001 문자열의 인덱스 0 번은 A 2번 전까지 - A 임  AA를 가져옴
		int num = Integer.parseInt(recentNum.substring(2)); // 인덱스 번호 2 부터 끝까지..
		num++;
		
		return code+String.format("%04d", num);  //4는 자릿수, 0은 빈 자릿수를 0으로 채움
	}




	public List<ReservationBean> getMyResInfo(String memberId) {
		String sql = "select res_no,seat_no,id, to_char(r_date, 'yyyy-mm-dd') res_date from reservation where id = ? and trunc(r_date, 'dd') >= trunc(sysdate, 'dd')";
		List<ReservationBean> list = new ArrayList<ReservationBean>();
		try {
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, memberId);
			rs = pstmt.executeQuery();
			
			while(rs.next()){
				ReservationBean bean = new ReservationBean();
				bean.setrNo(rs.getString("res_no"));
				bean.setSeatNo(rs.getString("seat_no"));
				bean.setId(memberId);
				bean.setrDate(rs.getString("res_date"));
				list.add(bean);
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return list;
	}

	public List<ReservationBean> getTodaySeatList() {
		
		List<ReservationBean> list = new ArrayList<ReservationBean>();
		
		try{
		
			String sql = "select " +
							"s.seat_no, " +
							"case when r.r_date is not null then 'true' else 'false' end reserved " +
						"from " +
							"seat s " + 
							"left outer join ( " +
								"select seat_no, r_date " + 
								"from reservation " + 
								"where trunc(r_date, 'dd') = trunc(to_date('2015-07-17', 'yyyy-mm-dd'), 'dd')) r " + 
							"on s.seat_no = r.seat_no " +
						"order by " +
							"s.seat_no asc ";

			
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			while(rs.next()){
				ReservationBean bean = new ReservationBean();
				bean.setSeatNo(rs.getString("seat_no"));
				bean.setReserved(rs.getString("reserved"));
				list.add(bean);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return list;
	}


}


