package com.homepage.reservation.services;

import java.util.List;

import com.homepage.reservation.beans.ReservationBean;

public interface ReservationService {

	void reserve(ReservationBean bean);

	void deleteReservationInfo(String[] resNoArr);

	List<ReservationBean> getMyResInfo(String memberId);

	List<ReservationBean> getTodaySeatList();

}
