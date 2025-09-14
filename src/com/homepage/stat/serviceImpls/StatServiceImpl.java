package com.homepage.stat.serviceImpls;

import java.util.Date;
import java.util.List;

import com.homepage.stat.beans.StatBean;
import com.homepage.stat.daos.JdbcRentStatDao;
import com.homepage.stat.services.StatService;

/**
 * 
 * @author 김기태(musicovery12@naver.com)
 * @date 2015-07-01
 * @story 도서 대여 통계 파트의 서비스계층 구현 클래스.
 */


public class StatServiceImpl implements StatService {

	// DAO
	private JdbcRentStatDao rentStatDao = JdbcRentStatDao.getInstance();
	
	// 싱글톤
	private static StatServiceImpl statServiceImpl = new StatServiceImpl();
	private StatServiceImpl() {}
	public static StatServiceImpl getInstance(){
		return statServiceImpl;
	}
	
	@Override
	public List<StatBean> getFavBookByCat(String bookCategoryCode, Date date) {
		return rentStatDao.getRentStatByCat(bookCategoryCode, date);
	}
	
	@Override
	public List<StatBean> getFavBookByAgeGroup(String ageGrp, Date date) {
		List<StatBean> list = rentStatDao.getRentStatByAgeGroup(ageGrp, date);
		
		int totalRentCount = 0;
		
		for(StatBean bean : list)
			totalRentCount += Integer.parseInt(bean.getRentCnt());
		
		for(StatBean bean : list){
			float rentCnt = Float.parseFloat(bean.getRentCnt());
			float rentCntRatio = rentCnt / (float)totalRentCount * 100f;
			bean.setRentCntRatio(String.valueOf(rentCntRatio));
		}
		
		return list;
	}

}
