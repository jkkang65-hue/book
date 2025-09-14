package com.homepage.reservation.beans;

/**
 * @author developer
 *
 */
public class ReservationBean {
	private String seatNo; // 자리번호
	private String rDate; // 예약날짜
	private String opHour; // 운영시간
	private String rNo; // 예약번호
	private String policy;
	private String id;
	private String reserved; // 해당 좌석이 예약 되어있는지 확인. DB에서 가져오는 것이 아님
	private String seatName; // 좌석이름. 1번 자리, 2번 자리, 3번 자리, ...


	public String getSeatName() {
		return seatName;
	}

	public void setSeatName(String seatName) {
		this.seatName = seatName;
	}

	public String getReserved() {
		return reserved;
	}

	public void setReserved(String reserved) {
		this.reserved = reserved;
	}

	public boolean isSeatTaken() {
		return seatTaken;
	}

	public void setSeatTaken(boolean seatTaken) {
		this.seatTaken = seatTaken;
	}

	private boolean seatTaken;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(String seatNo) {
		this.seatNo = seatNo;
	}

	public String getrDate() {
		return rDate;
	}

	public void setrDate(String rDate) {
		this.rDate = rDate;
	}

	public String getOpHour() {
		return opHour;
	}

	public void setOpHour(String opHour) {
		this.opHour = opHour;
	}

	public String getrNo() {
		return rNo;
	}

	public void setrNo(String rNo) {
		this.rNo = rNo;
	}

	public String getPolicy() {
		return policy;
	}

	public void setPolicy(String policy) {
		this.policy = policy;
	}

	/*
	 * date : 2015.6.22; Author : 김요한; story : ..
	 */

}
