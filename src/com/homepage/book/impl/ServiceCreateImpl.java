package com.homepage.book.impl;

import com.homepage.book.dao.BookDAO;
import com.homepage.book.service.ServiceCreate;

/*
 * 생성 날짜  ?? 까먹..
 * 수정 날짜2015-07-14
 * 김진선
 * 까먹날짜 Story - 씨리얼 넘버 생성
 * 수정날짜 Story - 분류값을 시리얼 넘버로 변경메서드
 */

public class ServiceCreateImpl implements ServiceCreate{
	
	BookDAO dao = BookDAO.getInstance();
	@Override
	public String bookSerialNumberGenerator(String bookCategory, String bTitle, String author, String bGroupCode) {//aa/bb/cc
		// TODO Auto-generated method stub
		//dumyAddition();	//목록을 검색 조건으로 걸르기전 모든 더미값 벡터에 넣기//디비와 연결후 주석 처리
		
		String bookSerialNumber="";
		String firstCategory=bookCategory.substring(0,bookCategory.indexOf("/"));//문자열의 0번째부터 /가 있는 곳의 문자열까지 잘라서 넣는다.//aa
		String tempSecondCategory=bookCategory.substring(bookCategory.indexOf("/")+1);//bb/cc
		String secondCategory="";//값을 넣기 전 초기화
		String thirdCategory="";//값을 넣기 전 초기화
		secondCategory=tempSecondCategory.contains("/") ? tempSecondCategory.substring(0,tempSecondCategory.indexOf("/")) : tempSecondCategory;
		//첫번째 분류 즉 대분류와 "/"표시를 삭제한 값을두번째 tempSecondCategory에  넣은후 tempsecondCategory에  "/" 가 없으면 SecondCategory에 tempSecondCategory를 넣고 "/"가있으면 tempSecondCategory열중 "/" 앞의 문자열을 넣는다.
		thirdCategory=tempSecondCategory.contains("/") ? tempSecondCategory.substring(tempSecondCategory.indexOf("/")+1,tempSecondCategory.length()) : "";
		//첫번째 분류 즉 대분류와 "/"표시를 삭제한 값을두번째 tempSecondCategory에  넣은후 tempSecondCategory에 "/" 가 없으면 ThirdCategory에 널값을 넣고  "/"가있으면 tempSecondCategory열중 "/"+1부터 그 뒤의 문자열을 넣는다.
		
		bookSerialNumber+=FirstSerialNumberGenerator(firstCategory);
		bookSerialNumber+=SecondSerialNumberGenerator(secondCategory);
		bookSerialNumber+=ThirdSerialNumberGenerator(thirdCategory);
		//이 뒤에 모든 데이터들의 넘버를 같은자리에 같은데이터 값을 가진것들을 검색하면서 카운트를 올리고 +1 해서  += 를 시켜준후 동일 책
		bookSerialNumber+=FourthSerialNumberGenerator(bTitle,bGroupCode);//
		//책분류의 값이 동일한 것들을 쭉 비교하면서 동일한 만큼 카운트를 올리고 +1시킨다음 세자릿수 맞춰서 
		bookSerialNumber+=FifthSerialNumberGenerator(bTitle);//맵 해시맵 객체를 생성해서 bookVO를 넣게 되면 파라미터를 한번 더 감싸야 하는 부분?
		
		return bookSerialNumber;
	}

	@Override
	public String FirstSerialNumberGenerator(String bookCategory) {
		// TODO Auto-generated method stub
		String firstSerialNumber="";
		
		switch (bookCategory) {//참고 교보문고의 분류 참고함
		case "소설": 
			firstSerialNumber="01";
			break;
		case "시":
			firstSerialNumber="02";
			break;
		case "수필":
			firstSerialNumber="03";
			break;
		

		default:
			firstSerialNumber="에러..";
			break;
		}
		
		return firstSerialNumber;
	}

	@Override
	public String SecondSerialNumberGenerator(String bookCategory) {
		// TODO Auto-generated method stub
		String secondSerialNumber="";
		
		switch (bookCategory) {
		case "고전소설": case "시조": case "인물수필":
			secondSerialNumber="01";
			break;

		case "세계소설": case "현대시": case "지혜수필":
			secondSerialNumber="02";
			break;

		case "추리소설": case "사랑시": case "테마수필":
			secondSerialNumber="03";
			break;

		case "테마소설": case "한시": case "명언수필":
			secondSerialNumber="04";
			break;

		case "역사소설": case "명시모음": case "상식수필":
			secondSerialNumber="05";
			break;

		case "판타지소설": case "그림시": case "인생수필":
			secondSerialNumber="06";
			break;

		case "무협소설": case "다른나라시": case "명상수필":
			secondSerialNumber="07";
			break;

		case "퓨전소설": case "감성수필":
			secondSerialNumber="08";
			break;

		case "탈무드수필":
			secondSerialNumber="09";
			break;

		case "나라별수필":
			secondSerialNumber="10";
			break;

		case "":
			secondSerialNumber="11";
			break;



		default:
			break;
		}
		
		return secondSerialNumber;
	}

	@Override
	public String ThirdSerialNumberGenerator(String bookCategory) {
		// TODO Auto-generated method stub
		String thirdSerialNumber="";
		
		switch (bookCategory) {
		case "":
			thirdSerialNumber="00";
			break;
		case "한국고전": case "미국": case "한국추리":
			thirdSerialNumber="01";
			break;

		case "일본고전": case "일본": case "일본추리":
			thirdSerialNumber="02";
			break;

		case "중국고전": case "중국": case "중국추리":
			thirdSerialNumber="03";
			break;

		case "러시아고전": case "러시아": case "영미추리":
			thirdSerialNumber="04";
			break;

		case "유럽고전": case "유럽": case "유럽추리":
			thirdSerialNumber="05";
			break;

		case "아시아고전": case "아시아": case "아시아추리":
			thirdSerialNumber="06";
			break;

		case "아프리카고전": case "아프리카": case "기타추리":
			thirdSerialNumber="07";
			break;

		case "기타고전": case "기타나라":
			thirdSerialNumber="08";
			break;

		case "defaut1":
			thirdSerialNumber="09";
			break;

		case "defaut2":
			thirdSerialNumber="10";
			break;

		case "defaut3":
			thirdSerialNumber="11";
			break;
			
		default:
			break;
		}
		
		return thirdSerialNumber;
	}

	@Override
	public String FourthSerialNumberGenerator(String bTitle,String bGroupCode) {
		String fourthSerialNumber="";
		
		fourthSerialNumber=dao.Serial4thNumberGen(bTitle, bGroupCode);
				
		return fourthSerialNumber;//해당 4번째 파트의 시리얼 넘버를 리턴한다.
	}

	@Override
	public String FifthSerialNumberGenerator(String bookTitle) {
		
		String fifthSerialNumber=dao.Serial5thNumberGen( bookTitle);
				
		return fifthSerialNumber;//넘겨준다.
	}


	@Override
	public String tobGroupBybGroupCodeFomater(String bookCategory) {
		String bGroupCode="";
		
		String firstCategory=bookCategory.substring(0,bookCategory.indexOf("/"));//문자열의 0번째부터 /가 있는 곳의 문자열까지 잘라서 넣는다.//aa
		String tempSecondCategory=bookCategory.substring(bookCategory.indexOf("/")+1);//bb/cc
		String secondCategory="";//값을 넣기 전 초기화
		String thirdCategory="";//값을 넣기 전 초기화
		secondCategory=tempSecondCategory.contains("/") ? tempSecondCategory.substring(0,tempSecondCategory.indexOf("/")) : tempSecondCategory;
		//첫번째 분류 즉 대분류와 "/"표시를 삭제한 값을두번째 tempSecondCategory에  넣은후 tempsecondCategory에  "/" 가 없으면 SecondCategory에 tempSecondCategory를 넣고 "/"가있으면 tempSecondCategory열중 "/" 앞의 문자열을 넣는다.
		thirdCategory=tempSecondCategory.contains("/") ? tempSecondCategory.substring(tempSecondCategory.indexOf("/")+1,tempSecondCategory.length()) : "";
		//첫번째 분류 즉 대분류와 "/"표시를 삭제한 값을두번째 tempSecondCategory에  넣은후 tempSecondCategory에 "/" 가 없으면 ThirdCategory에 널값을 넣고  "/"가있으면 tempSecondCategory열중 "/"+1부터 그 뒤의 문자열을 넣는다.
		
		bGroupCode+=FirstSerialNumberGenerator(firstCategory);
		bGroupCode+=SecondSerialNumberGenerator(secondCategory);
		bGroupCode+=ThirdSerialNumberGenerator(thirdCategory);
		
		return bGroupCode;
	}

	@Override
	public String bGroupCodeByKDCCodeFormeter(String bGroupCode) {
		// TODO Auto-generated method stub
		String kdcCode="";
		switch (bGroupCode) {
		
		case "010101": 
		case "010102":
		case "010103":
		case "010104":
		case "010201":
		case "010202":
		case "010203":
		case "010301":
		case "010302":
		case "010303":
		case "020101":
			kdcCode="800";
			
			break;

		default:
			kdcCode="000000";
			break;
		}
		return kdcCode;
	}


}
