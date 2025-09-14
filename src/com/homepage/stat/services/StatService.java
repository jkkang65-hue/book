package com.homepage.stat.services;

import java.util.Date;
import java.util.List;

import com.homepage.stat.beans.StatBean;

/**
 * 
 * @author developer
 * @date 2015-07-01
 * @story 도서 대여 통계 서비스를 위한 서비스 계층 인터페이스
 */
public interface StatService {
	
	public List<StatBean> getFavBookByAgeGroup(String ageGrp, Date date);
	
	public List<StatBean> getFavBookByCat(String bookCategory, Date date);

	

}
