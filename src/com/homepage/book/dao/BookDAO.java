package com.homepage.book.dao;

import java.sql.Connection;
//import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
//import java.util.Date;
import java.util.List;

import com.homepage.book.beans.BookBean;
import com.homepage.book.impl.ServiceCreateImpl;

import com.homepage.util.DBmanager;

/*
 * 2015-07-13
 * 김진선
 * 북 dbc를 대신할 DAO클래스 추가
 */
public class BookDAO {
	public final String DB_URL = "jdbc:oracle:thin:@localhost:1521:xe";
	public final String DB_USERNAME = "book";
	public final String DB_PASSWORD = "book";

	BookBean bean;
	
	// [패턴] <- 샘께서 설명 하시지 않으셧던 부분..
	Connection conn;
	PreparedStatement pstmt;
	Statement stmt;
	ResultSet rs;

	// 현재 이 DAO클래스가 여러개 생성되는 것을 방지 하기 위한
	// 싱글톤 패턴
	private static BookDAO dao = new BookDAO();

	private BookDAO() {
		conn = DBmanager.getConnection();
	}

	public static BookDAO getInstance() {
		return dao;
	}

	public String kdcValueJoin(String kdcCode) {
		String sql = "select K.KDC_VALUE from KDC k where K.KDC_CODE like '" + kdcCode + "'";
		String kdcValue = "";
		try {
			// [패턴]
			conn = DBmanager.getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);

			if (rs.next()) {
				kdcValue = rs.getString("KDC_VALUE");
			}
			// [패턴]

		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("public String kdcValueJoin(String kdcCode)에러");
		}

		return kdcValue;
	}

	//프론트 단의 인기도 라는 것을 조인 하기 위한 메서드
	public String rCntJoin(String bookSerialNo) {

		String sql = "select count(*) from Rent r where R.STATE like '1' and R.BOOK_SERIAL_NO like '" +bookSerialNo+ "'";
		String sRentCount = "";
		try {
			// [패턴] 아래의 두 개(stmt1,rs1)는 필드변수가 메인 검색을 위한 값이 들어있기때문에 일부러 겹치지 않을려고  따로 씀.. 
			//이거 몰르고 필드에 있는거 덥어 썻다가 3일 헤멧음 수정하지 마3;
			Statement stmt1 = conn.createStatement();;
			ResultSet rs1 = stmt1.executeQuery(sql);

			if (rs1.next()) {
				sRentCount = rs1.getString("COUNT(*)");
			}
			// [패턴]
		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("public String rCntJoin(String bookSerialNo)에러");
		}
		
		return sRentCount;
	}
	
	public String code4thNullPointEx(String bTitle, String bGroupCode) {
		String fouthNumber="";
		String sql="select count(B.BOOK_GROUP_CODE) from book b where B.BOOK_GROUP_CODE like '"+bGroupCode+"'";
		try {
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			if (rs.next()) {
				fouthNumber=rs.getString("COUNT(B.BOOK_GROUP_CODE)");
			}
			
			System.out.println("rs.getString(\"COUNT(B.BOOK_GROUP_CODE)\");의 실행 결과->"+fouthNumber);
			int gender=Integer.parseInt(fouthNumber);
			gender++;
			fouthNumber=""+gender;
			if(fouthNumber.length()==1){
				fouthNumber="00"+fouthNumber;
			}else if(fouthNumber.length()==2){
				fouthNumber="0"+fouthNumber;
			}else{ }
		}catch (Exception e2) {
			e2.printStackTrace();
			System.out.println("sql=\"select count(B.BOOK_GROUP_CODE) from book b where B.BOOK_GROUP_CODE like '\"+bGroupCode+\"'\"; 문 에러");
		}
		return fouthNumber;
	}

	public String Serial4thNumberGen(String bTitle, String bGroupCode) {
		String fouthNumber="";
		System.out.println("책제목 - "+bTitle);
		System.out.println("책분류코드- "+bGroupCode);
		String sql="select B.BOOK_TITLE from book b where B.BOOK_TITLE like '"+bTitle+"'";
		
		try {
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
						
			if (rs.next()) {	
				fouthNumber =rs.getString("BOOK_TITLE");	
			}
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
			if(fouthNumber.equals("")){// 이프문인줄 알았으나.. 해당 조건이 검색 값이 널 인경우 예외 처리 하므로 이프문이 아닌 트라이 캐치문으로 널포인트 조정하도록 바꿧다. 
				sql="select count(B.BOOK_GROUP_CODE) from book b where B.BOOK_GROUP_CODE like '"+bGroupCode+"'";
				try {
					conn = DBmanager.getConnection();
					pstmt = conn.prepareStatement(sql);
					rs = pstmt.executeQuery();
					if (rs.next()) {	
						fouthNumber=rs.getNString("COUNT(B.BOOK_GROUP_CODE)");	
					}
					int gender=Integer.parseInt(fouthNumber);
					gender++;
					fouthNumber=""+gender;
					if(fouthNumber.length()==1){
						fouthNumber="00"+fouthNumber;
					}else if(fouthNumber.length()==2){
						fouthNumber="0"+fouthNumber;
					}else{ }
				} catch (Exception e) {
					// TODO: handle exception
				}
			}else{
				sql="select B.BOOK_SERIAL_NO from book b where B.BOOK_TITLE like '"+bTitle+"'";
				try {
					conn = DBmanager.getConnection();
					pstmt = conn.prepareStatement(sql);
					rs = pstmt.executeQuery();
					if (rs.next()) {	
						String serialNo = rs.getString("BOOK_SERIAL_NO");
						fouthNumber=serialNo.substring(6, 9);
						}
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
				
		System.out.println("fouthNumber->"+fouthNumber);
		return fouthNumber;
	}
	public String Serial5thcheck(String bTitle) {
		String sql="",serialNo="",fifthNumber="";
		
		sql="select B.BOOK_SERIAL_NO from book b where B.BOOK_TITLE like '"+bTitle+"'";
		try {
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			if(rs.next()){
				serialNo =rs.getString("BOOK_SERIAL_NO");
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Serial5thcheck(String bTitle) 에러");
		}
		int gender=Integer.parseInt(serialNo.substring(9));
		gender++;
		fifthNumber=""+gender;
		return fifthNumber;
	}
	public String Serial5thNumberGen(String bTitle) {
		String fifthNumber="";
		String sql="select B.BOOK_TITLE from book b where B.BOOK_TITLE like '"+bTitle+"'";
		
		try {
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			if(rs.next()){
				fifthNumber =rs.getString("BOOK_TITLE");
			}
			if(fifthNumber.equals("")){
				fifthNumber="1";
			}else{
				fifthNumber=Serial5thcheck(bTitle);
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Serial5thNumberGen(String bTitle, String bGroupCode) 에러");
		}
		System.out.println("fifthNumber->"+fifthNumber);
		return fifthNumber;
	}
	
	public void setBookInfoAddtion(BookBean bean) {
		
		String sql = "insert into book ( book_title , author , img_addr , press_day , entrada , book_serial_no , publisher , book_group_code , kdc_code ) "
				+ "values (? , ? , ? , ? , ? , ? , ? , ? , ? )";
		try {
			
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, bean.getbTitle());
			pstmt.setString(2, bean.getAuthor());
			pstmt.setString(3, bean.getbPicture());
			pstmt.setString(4, bean.getPressDate());
			pstmt.setString(5, bean.getEntrada());
			pstmt.setString(6, bean.getSerialNo());
			pstmt.setString(7, bean.getPublisher());
			pstmt.setString(8, bean.getbGroupCode());
			pstmt.setString(9, bean.getbKDCCode());
			
			System.out.println("pstmt.executeUpdate(); 시작");
			
			pstmt.executeUpdate();
			
			System.out.println("DAO pstmt.executeUpdate(); 통과 데이터베이스에 값입력완료.");

		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("BookDAO 에서 에러가 발생 !!");
		}

	}

	

	// 일단 기본적으로 모든 더미값을 가져오기 위한
	// 리스트 반환 타입의 메소드 생성 
	public List<BookBean> getBookFullList() {
		// 해당 리스트의 데이터 타입이 DATE인 것의 포멧을 보기 편하게 심플 데이트 포멧으로 양식 변경
		DateFormat dateFormat = new SimpleDateFormat("yyyy년 MM월 dd일");

		// 해당 메소드의 데이터를 담아서 반환시킬 리스트생성
		List<BookBean> list = new ArrayList<BookBean>();
		// 알아서 익히든 설명하든..ㅠ_ㅠ;


		// 데이터 베이스에서 북 테이블 의 모든 더미값을 받아오는 내용의
		// 쿼리문을 String변수를 생성하여 저장하고..
		String sql = "select "
				+ "book.book_title, book.author, book.img_addr, book.press_day, book.entrada, book.book_serial_no, book.publisher, "
				+ "grp.book_group_code, grp.book_group_value, kdc.kdc_code, kdc.kdc_value '' \"RENT_COUNT\""
				+ "from book " + "join book_group grp on book.book_group_code = grp.book_group_code "
				+ "join kdc on book.kdc_code = kdc.kdc_code";
		try {
			// [패턴]
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			System.out.println(
					"책 제목\t저자\t\t겉표지 이미지주소\t\t\t\t\t\t\t프레스데이(?)\t\t엔트라다(?)\t\t\t일련번호\t출판사\t\t분류코드\t분류\t\t\t\t\tKDC코드\tKDC\t빌린횟수");
			while (rs.next()) {
				// [패턴]
				String bookTitle = "", author = "", imgAddr = "", pressDay = "", entrada = "", bookSerialNo = "",
						publisher = "", bookGroupValue = "", bookGroupCode = "", kdcValue = "", kdcCode = "",
						rentCount = "";

				bookTitle = rs.getString("BOOK_TITLE");
				author = rs.getString("AUTHOR");
				imgAddr = rs.getString("IMG_ADDR");
				pressDay = rs.getString("PRESS_DAY");
				entrada = rs.getString("ENTRADA");
				bookSerialNo = rs.getString("BOOK_SERIAL_NO");
				publisher = rs.getString("PUBLISHER");
				bookGroupCode = rs.getString("BOOK_GROUP_CODE");
				bookGroupValue = rs.getString("BOOK_GROUP_VALUE"); // 수정됨 CODE
																	// -> VALUE
				kdcCode = rs.getString("KDC_CODE");
				kdcValue = rs.getString("KDC_VALUE"); // 수정됨 CODE -> VALUE
				rentCount = rCntJoin(bookSerialNo);

				// 데이터 베이스의 모든 데이터를 반환 하기 위해..
				// 빈 객체를 만들어 값을 셋팅 후 리스트에 추가하기
				BookBean bean = new BookBean();
				bean.setbTitle(bookTitle);
				bean.setAuthor(author);
				bean.setbPicture(imgAddr);
				bean.setPressDate(dateFormat.format(dateFormat.parse(pressDay)));
				bean.setEntrada(dateFormat.format(dateFormat.parse(entrada)));
				bean.setSerialNo(bookSerialNo);
				bean.setPublisher(publisher);
				bean.setbGroupCode(bookGroupCode);
				bean.setbGroup(bookGroupValue);
				bean.setbKDCCode(kdcCode);
				bean.setbKDC(kdcValue);
				bean.setRentCount(Integer.parseInt(rentCount));

				list.add(bean);
				// 아래는 값이 제대로 넘어오고 있나 확인 하기 위한
				// 콘솔창에 찍어보기!
				System.out.print(bean.getbTitle() + "\t\t");
				System.out.print(bean.getAuthor() + "\t\t");
				System.out.print(bean.getbPicture() + "\t");
				System.out.print(bean.getPressDate() + "\t");
				System.out.print(bean.getEntrada() + "\t");
				System.out.print(bean.getSerialNo() + "\t");
				System.out.print(bean.getPublisher() + "\t");
				System.out.print(bean.getbGroupCode() + "\t");
				System.out.print(bean.getbGroup() + "\t");
				System.out.print(bean.getbKDCCode() + "\t");
				System.out.print(bean.getbKDC() + "\t");
				System.out.println();
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return list;
	}
	
	//책고유번호로 검색을 위한 메서드
	public List<BookBean> getBSSearchList(String bookSerialNo) {
		// 해당 메소드의 데이터를 담아서 반환시킬 리스트생성
		List<BookBean> list = new ArrayList<BookBean>();
		
		String sql="select B.BOOK_TITLE, B.AUTHOR, B.PRESS_DAY, B.KDC_CODE, B.PUBLISHER, "
				+ "B.BOOK_SERIAL_NO, B.IMG_ADDR, '' \"RENT_COUNT\"" 
				+ "from book b "
				+ "where B.BOOK_SERIAL_NO like '" + bookSerialNo + "'";
		String bookTitle = "", author = "", imgAddr = "", pressDay = "", bookSerialNo1 = "", publisher = "",
				kdcCode = "", rentcount = "";
		try {
			// [패턴]
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				// [패턴]
				bookTitle = rs.getString("BOOK_TITLE");
				author = rs.getString("AUTHOR");
				imgAddr = rs.getString("IMG_ADDR");
				pressDay = rs.getString("PRESS_DAY");
				bookSerialNo1 = rs.getString("BOOK_SERIAL_NO");
				publisher = rs.getString("PUBLISHER");
				kdcCode = rs.getString("KDC_CODE");
				rentcount = rCntJoin(bookSerialNo1);

				// 데이터 베이스의 모든 데이터를 반환 하기 위해..
				// 빈 객체를 만들어 값을 셋팅 후 리스트에 추가하기
				bean = new BookBean();
				
				bean.setbTitle(bookTitle);
				bean.setAuthor(author);
				bean.setbPicture(imgAddr);
				// bean.setPressDate(dateFormat.format(dateFormat.parse(pressDay)));
				bean.setPressDate(pressDay);
				bean.setSerialNo(bookSerialNo1);
				bean.setPublisher(publisher);
				bean.setbKDCCode(kdcCode);
				bean.setRentCount(Integer.parseInt(rentcount));

				list.add(bean);
				
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		//정렬
		Collections.sort(list, new Comparator<BookBean>() {
			@Override
			public int compare(BookBean o1, BookBean o2) {
				int firstValue = 0;
		        int secondValue = 0;
		        
		        firstValue = (int) o1.getRentCount();
		        secondValue = (int) o2.getRentCount();
		         
		        // 내림차순 정렬
		        if (firstValue > secondValue) {
		            return -1;
		        } else if (firstValue < secondValue) {
		            return 1;
		        } else /* if (firstValue == secondValue) */ {
		            return 0;
		        }
			}
		});

		return list;
	}
	
	// 책 이름 검색을 위한 메서드//완료
		public List<BookBean> getBTSearchList(String bTitle) {

			// 해당 메소드의 데이터를 담아서 반환시킬 리스트생성
			List<BookBean> list = new ArrayList<BookBean>();

			String sql = "select B.BOOK_TITLE, B.AUTHOR, B.PRESS_DAY, B.KDC_CODE, B.PUBLISHER, "
					+ "B.BOOK_SERIAL_NO, B.IMG_ADDR, '' \"RENT_COUNT\"" 
					+ "from book b "
					+ "where B.BOOK_TITLE like '%" + bTitle + "%'";

			String bookTitle = "", author = "", imgAddr = "", pressDay = "", bookSerialNo = "", publisher = "",
					kdcCode = "", rentcount = "";
			try {
				// [패턴]
				conn = DBmanager.getConnection();
				pstmt = conn.prepareStatement(sql);
				rs = pstmt.executeQuery();

				while (rs.next()) {
					// [패턴]
					bookTitle = rs.getString("BOOK_TITLE");
					author = rs.getString("AUTHOR");
					imgAddr = rs.getString("IMG_ADDR");
					pressDay = rs.getString("PRESS_DAY");
					bookSerialNo = rs.getString("BOOK_SERIAL_NO");
					publisher = rs.getString("PUBLISHER");
					kdcCode = rs.getString("KDC_CODE");
					rentcount = rCntJoin(bookSerialNo);

					// 데이터 베이스의 모든 데이터를 반환 하기 위해..
					// 빈 객체를 만들어 값을 셋팅 후 리스트에 추가하기
					bean = new BookBean();
					
					bean.setbTitle(bookTitle);
					bean.setAuthor(author);
					bean.setbPicture(imgAddr);
					// bean.setPressDate(dateFormat.format(dateFormat.parse(pressDay)));
					bean.setPressDate(pressDay);
					bean.setSerialNo(bookSerialNo);
					bean.setPublisher(publisher);
					bean.setbKDCCode(kdcCode);
					bean.setRentCount(Integer.parseInt(rentcount));

					list.add(bean);
					
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			
			//정렬
			Collections.sort(list, new Comparator<BookBean>() {
				@Override
				public int compare(BookBean o1, BookBean o2) {
					int firstValue = 0;
			        int secondValue = 0;
			        
			        firstValue = (int) o1.getRentCount();
			        secondValue = (int) o2.getRentCount();
			         
			        // 내림차순 정렬
			        if (firstValue > secondValue) {
			            return -1;
			        } else if (firstValue < secondValue) {
			            return 1;
			        } else /* if (firstValue == secondValue) */ {
			            return 0;
			        }
				}
			});

			return list;
		}
	
	//출판사 검색 메서드
	public List<BookBean> getBPSearchList(String publisher) {
		// TODO Auto-generated method stub
		List<BookBean> list = new ArrayList<BookBean>();

		String sql = "select B.BOOK_TITLE, B.AUTHOR, B.PRESS_DAY, B.KDC_CODE, B.PUBLISHER, "
				+ "B.BOOK_SERIAL_NO, B.IMG_ADDR, '' \"RENT_COUNT\"" 
				+ "from book b "
				+ "where B.PUBLISHER like '%" + publisher + "%'";

		String bookTitle = "", author = "", imgAddr = "", pressDay = "", bookSerialNo = "", publisher1 = "",
				kdcCode = "", rentcount = "";
		try {
			// [패턴]
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				// [패턴]
				bookTitle = rs.getString("BOOK_TITLE");
				author = rs.getString("AUTHOR");
				imgAddr = rs.getString("IMG_ADDR");
				pressDay = rs.getString("PRESS_DAY");
				bookSerialNo = rs.getString("BOOK_SERIAL_NO");
				publisher1 = rs.getString("PUBLISHER");
				kdcCode = rs.getString("KDC_CODE");
				rentcount = rCntJoin(bookSerialNo);

				// 데이터 베이스의 모든 데이터를 반환 하기 위해..
				// 빈 객체를 만들어 값을 셋팅 후 리스트에 추가하기
				bean = new BookBean();
				
				bean.setbTitle(bookTitle);
				bean.setAuthor(author);
				bean.setbPicture(imgAddr);
				// bean.setPressDate(dateFormat.format(dateFormat.parse(pressDay)));
				bean.setPressDate(pressDay);
				bean.setSerialNo(bookSerialNo);
				bean.setPublisher(publisher1);
				bean.setbKDCCode(kdcCode);
				bean.setRentCount(Integer.parseInt(rentcount));

				list.add(bean);
				
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		//정렬
		Collections.sort(list, new Comparator<BookBean>() {
			@Override
			public int compare(BookBean o1, BookBean o2) {
				int firstValue = 0;
		        int secondValue = 0;
		        
		        firstValue = (int) o1.getRentCount();
		        secondValue = (int) o2.getRentCount();
		         
		        // 내림차순 정렬
		        if (firstValue > secondValue) {
		            return -1;
		        } else if (firstValue < secondValue) {
		            return 1;
		        } else /* if (firstValue == secondValue) */ {
		            return 0;
		        }
			}
		});

		return list;
	}
	
	//책 그룹 검색 메서드//완료
	public List<BookBean> getBGSearchList(String bookGroup) {
		
		System.out.println("getBGSearchList(String bookGroup)시작bookGroup->"+bookGroup);
		// 해당 메소드의 데이터를 담아서 반환시킬 리스트생성
		List<BookBean> list = new ArrayList<BookBean>();

		// 해당 리스트의 데이터 타입이 DATE인 것의 포멧을 보기 편하게 심플 데이트 포멧으로 양식 변경
		// DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");

		ServiceCreateImpl sc = new ServiceCreateImpl();
		String bGroupCode = sc.tobGroupBybGroupCodeFomater(bookGroup);
		System.out.println("bGroupCode->"+bGroupCode);

		String sql="";
		
		try {
			sql = "select B.BOOK_TITLE, B.AUTHOR, B.IMG_ADDR, B.PRESS_DAY, B.ENTRADA, B.BOOK_SERIAL_NO, "+
					 "B.PUBLISHER, B.BOOK_GROUP_CODE, B.KDC_CODE, '' \"RENT_COUNT\" "+
					 "from book b "+
					 "where B.BOOK_GROUP_CODE like '"+bGroupCode+"'";
			
			int count=0;
			
			String bTitle="",author="",img="",pressDay="",entrada="",serialNo="",publisher="",bGroupCode1="",kdcCode="",rentCount=""; 
			
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				
				count++;
				bean = new BookBean();
				
				bTitle=rs.getString("BOOK_TITLE");
				author=rs.getString("AUTHOR");
				img=rs.getString("IMG_ADDR");
				pressDay=rs.getString("PRESS_DAY");
				entrada=rs.getString("ENTRADA");
				serialNo=rs.getString("BOOK_SERIAL_NO");
				publisher=rs.getString("PUBLISHER");
				bGroupCode1=rs.getString("BOOK_GROUP_CODE");
				kdcCode=rs.getString("KDC_CODE");
				rentCount=rCntJoin(serialNo);
				
				bean.setbTitle(bTitle);
				bean.setAuthor(author);
				bean.setbPicture(img);
				bean.setPressDate(pressDay);
				bean.setEntrada(entrada);
				bean.setSerialNo(serialNo);
				bean.setPublisher(publisher);
				bean.setbGroupCode(bGroupCode1);
				bean.setbKDCCode(kdcCode);
				bean.setRentCount(Integer.parseInt(rentCount));
								
				list.add(bean);
								
			}
			System.out.println("검색된 리스트 갯수"+list.size());
			
		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println("BOOKDAO-GROUP-LIST");
		}
		
		// 정렬..
		Collections.sort(list, new Comparator<BookBean>() {
			@Override
			public int compare(BookBean o1, BookBean o2) {
				int firstValue = 0;
		        int secondValue = 0;
		        
		        firstValue = (int) o1.getRentCount();
		        secondValue = (int) o2.getRentCount();
		         
		        // 내림차순 정렬
		        if (firstValue > secondValue) {
		            return -1;
		        } else if (firstValue < secondValue) {
		            return 1;
		        } else /* if (firstValue == secondValue) */ {
		            return 0;
		        }
			}
		});

		return list;
	}
	
	//저자명 검색을 위한 메서드
	public List<BookBean> getBASearchList(String author) {

		// 해당 메소드의 데이터를 담아서 반환시킬 리스트생성
		List<BookBean> list = new ArrayList<BookBean>();

		String sql = "select B.BOOK_TITLE, B.AUTHOR, B.PRESS_DAY, B.KDC_CODE, B.PUBLISHER, "
				+ "B.BOOK_SERIAL_NO, B.IMG_ADDR, '' \"RENT_COUNT\"" 
				+ "from book b "
				+ "where B.AUTHOR like '" + author + "'";

		System.out.println("no.\t겉표지 이미지주소\t\t\t\t\t\t\t책 제목\t저자\t\t\t출판사\t\t\t일련번호\t\t출판일\t\tKDC코드\t인기도");
		String bookTitle = "", author1 = "", imgAddr = "", pressDay = "", bookSerialNo = "", publisher = "",
				kdcCode = "", rentcount = "";
		try {
			// [패턴]
			conn = DBmanager.getConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				// [패턴]
				bookTitle = rs.getString("BOOK_TITLE");
				author1 = rs.getString("AUTHOR");
				imgAddr = rs.getString("IMG_ADDR");
				pressDay = rs.getString("PRESS_DAY");
				bookSerialNo = rs.getString("BOOK_SERIAL_NO");
				publisher = rs.getString("PUBLISHER");
				kdcCode = rs.getString("KDC_CODE");
				rentcount = rCntJoin(bookSerialNo);
			
				// 데이터 베이스의 모든 데이터를 반환 하기 위해..
				// 빈 객체를 만들어 값을 셋팅 후 리스트에 추가하기
				bean = new BookBean();
				
				bean.setbTitle(bookTitle);
				bean.setAuthor(author1);
				bean.setbPicture(imgAddr);
				bean.setPressDate(pressDay);
				bean.setSerialNo(bookSerialNo);
				bean.setPublisher(publisher);
				bean.setbKDCCode(kdcCode);
				bean.setRentCount(Integer.parseInt(rentcount));

				list.add(bean);
				
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		//정렬
		Collections.sort(list, new Comparator<BookBean>() {
			@Override
			public int compare(BookBean o1, BookBean o2) {
				int firstValue = 0;
		        int secondValue = 0;
		        
		        firstValue = (int) o1.getRentCount();
		        secondValue = (int) o2.getRentCount();
		         
		        // 내림차순 정렬
		        if (firstValue > secondValue) {
		            return -1;
		        } else if (firstValue < secondValue) {
		            return 1;
		        } else /* if (firstValue == secondValue) */ {
		            return 0;
		        }
			}
		});

		return list;
	}

	
}
