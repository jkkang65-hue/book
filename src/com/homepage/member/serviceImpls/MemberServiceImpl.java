package com.homepage.member.serviceImpls;

import java.util.HashMap;
import java.util.Map;

import com.homepage.member.beans.MemberBean;
import com.homepage.member.daos.MemberDao;
import com.homepage.member.service.MemberService;

public class MemberServiceImpl implements MemberService  {
/*===== 필드 ======*/	
	MemberBean bean = new MemberBean();
	Map<String,Object> map = new HashMap<String,Object>();
/*===== 생성자 =====*/	
	private static MemberServiceImpl msi = new MemberServiceImpl();
	private MemberServiceImpl() {}
	private MemberDao dao = MemberDao.getInstance();
	public static MemberServiceImpl getInstance(){
		return msi;
	}

	 
/*==== 멤버메소드 =====*/	    
	
	@Override
	public void addMember(MemberBean bean) {
		dao.addMember(bean);
		
	}
	
	@Override
	public String login(MemberBean param) {
		System.out.println("서비스로 넘어온 ID"+param.getId());
		String msg = "";
		bean= MemberDao.getInstance().getElementById(param);
		
		System.out.println("맴버서비스 에러");
		System.out.println("빈에서 가져온 아이디 : "+bean.getId());
		if (bean.getId().equals(param.getId()) && 
				bean.getPass().equals(param.getPass())) {
			
		System.out.println("로그인 이프문통과");	
		
			msg = "환영합니다.";
		
		} else if(bean.getId().equals(param.getId()) &&
				!bean.getPass().equals(param.getPass())) {
			msg = "비밀번호가 일치하지 않습니다.";
		}else{
			msg = "등록된 아이디가 아닙니다.";
		}
		
		return msg;
	}
	
	
}
