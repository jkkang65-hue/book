package com.homepage.reservation.serviceImpl;

import java.util.List;

import com.homepage.reservation.beans.ReservationBean;
import com.homepage.reservation.daos.ReservationDAO;
import com.homepage.reservation.services.ReservationService;

public class ReservationServiceImpl implements ReservationService{

	private ReservationServiceImpl() {}
	private static ReservationServiceImpl impl = new ReservationServiceImpl();
	public static ReservationServiceImpl getInstance(){
		return impl;
	}
	
	private ReservationDAO dao = ReservationDAO.getInstance();
	
	@Override
	public void reserve(ReservationBean bean) {
		dao.reserve(bean);
	}

	@Override
	public void deleteReservationInfo(String[] resNoArr) {
		dao.deleteReservation(resNoArr);
		
	}

	@Override
	public List<ReservationBean> getMyResInfo(String memberId) {
		List<ReservationBean> list = dao.getMyResInfo(memberId);
		return list;
	}

	@Override
	public List<ReservationBean> getTodaySeatList() {
		List<ReservationBean> list = dao.getTodaySeatList();
		
		for(int i=0; i<list.size(); i++){
			ReservationBean bean = list.get(i);
			bean.setSeatName((i+1) + "번 자리");
		}
		
		return list;
	}



}
