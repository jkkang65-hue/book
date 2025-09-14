package com.homepage.stat.beans;

/**
 * @date 2015-07-01 
 * @author 김기태(musicovery12@naver.com)
 * @story StatService에서 사용하게 될 자바 빈 오브젝트
 *			- 일부 필요없는 변수들 제거함. (기능 제거)
 *			- rank 변수 추가 
 *
 * 
 */

/*
 *  ageGroup : 나이대
 *  rentCnt : 책 대여수
 *  bookBean : 책 빈(bean) 참조
 */


import com.homepage.book.beans.BookBean;

public class StatBean {
	private String statNo; // 통계 번호
	private String rentCnt; // 책 대여수
	private String rank; // 대여 순위
	private String rentCntRatio; // 전체 도서 대여 수를 기준으로 한  각 도서 대여 수 비율 
	private String ageGrp; // 나이대
	private BookBean bookBean; // 책 정보
	
	
	
	
	public String getRentCntRatio() {
		return rentCntRatio;
	}
	public void setRentCntRatio(String rentCntRatio) {
		this.rentCntRatio = rentCntRatio;
	}
	public String getStatNo() {
		return statNo;
	}
	public void setStatNo(String statNo) {
		this.statNo = statNo;
	}
	public String getAgeGrp() {
		return ageGrp;
	}
	public void setAgeGrp(String ageGrp) {
		this.ageGrp = ageGrp;
	}
	public String getRank() {
		return rank;
	}
	public void setRank(String rank) {
		this.rank = rank;
	}
	public String getRentCnt() {
		return rentCnt;
	}
	public void setRentCnt(String rentCnt) {
		this.rentCnt = rentCnt;
	}
	public BookBean getBookBean() {
		return bookBean;
	}
	public void setBookBean(BookBean bookBean) {
		this.bookBean = bookBean;
	}
	
	
}
