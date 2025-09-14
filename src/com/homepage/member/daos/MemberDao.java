package com.homepage.member.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import com.homepage.member.beans.MemberBean;
import com.homepage.util.DBmanager;

public class MemberDao {
	Connection conn;
	PreparedStatement pstmt;
     ResultSet rs; 
	MemberBean bean = new MemberBean();

	private MemberDao() {
		 conn = DBmanager.getConnection();
	}
	private static MemberDao dao = new MemberDao();
	public static MemberDao getInstance() {
		return dao;
	}

	public Connection getConnection() throws Exception {
		Connection conn = null;
		Context initContext = new InitialContext();
		Context envContext = (Context) initContext.lookup("java:/comp/env");
		DataSource ds = (DataSource) envContext.lookup("jdbc/myoracle");
		conn = ds.getConnection();
		return conn;
	}

	public void addMember(MemberBean bean) {
		
		String sql = "insert into member(id, pass, name, email, sent, ph, gender, birth, address, admin)"
				+ " values( ?, ?, ?, ?, ?, ?, ?, to_date(?, 'yyyy-mm-dd'), ?, ?)";
		try {

			
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, bean.getId());
			pstmt.setString(2, bean.getPass());
			pstmt.setString(3, bean.getName());
			pstmt.setString(4, bean.getEmail());
			pstmt.setInt(5, Integer.parseInt(bean.getSent()));
			pstmt.setInt(6, Integer.parseInt(bean.getPhone()));
			pstmt.setInt(7, Integer.parseInt(bean.getGender()));
			pstmt.setString(8, bean.getBirth());
			pstmt.setString(9, bean.getAddress());
			pstmt.setInt(10, Integer.parseInt(bean.getAdmin()));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("MemberDAO 에서 에러가 발생 !!");
		}finally{
			if(pstmt != null){
				try{
					pstmt.close();
				}catch(Exception e){}
			}
			if(conn!= null){
				try{
					conn.close();
				}catch(Exception e){}
			}
		}
	}


public MemberBean getElementById(MemberBean param ) {
          System.out.println("맴버 DAO파라미터"+param.getId());
      try {
    	 
          pstmt = conn.prepareStatement(
              "select * from MEMBER where id = ?");
          pstmt.setString(1, param.getId());
          rs = pstmt.executeQuery();
          if (rs.next()) { 
            	
            	bean.setId(rs.getString("ID"));
            	bean.setPass(rs.getString("PASS"));
            	bean.setName(rs.getString("EMAIL"));
            	bean.setSent(rs.getString("SENT"));
            	bean.setPhone(rs.getString("GENDER"));
            	bean.setBirth(rs.getString("BIRTH"));
            	bean.setAddress(rs.getString("ADDRESS"));
            	bean.setAdmin(rs.getString("ADMIN"));
            
          }
      } catch(Exception ex) {
         ex.printStackTrace();
      } 
      return bean;
 }
}