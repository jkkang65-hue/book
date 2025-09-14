package com.homepage.member.service;

import com.homepage.member.beans.MemberBean;

public interface MemberService {

	void addMember(MemberBean bean);

	public String login(MemberBean bean);
	
	
}

