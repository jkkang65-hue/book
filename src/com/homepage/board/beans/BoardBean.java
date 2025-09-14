package com.homepage.board.beans;

public class BoardBean {
	private String seqArticle; // 글 고유번호
	private String id; // 작성자 ==========>  아이디 가져오는 법 모름. 임시로 사용자로 부터 입력받게 만듦.
	private String title; // 글제목
	private String content; // 내용
	private String postingDate; // 작성일
	private String category; // 글분류
	private String readCount; // 조회수 ==========> 일단 임시로 임의의 숫자 넘길것.  넘기는 방법 모름.
	private String fileSrc; // 파일첨부
	private String boardCateNum; //게시판분류 번호
	
	/* =========================================================
	private String boardCateName;	 // boardCateNum 으로 바꿔 저장해야함. 일단 임시로 빼기.
	========================================================= */

//	private String comment; // 댓글
//	private int page; // 페이지쪽수 페이징으로 처리	
//	private int commentNo; // 댓글번호	
//	private Date regDate; // 댓글날짜
	
	public String getSeqArticle() {
		return seqArticle;
	}
	public void setSeqArticle(String seqArticle) {
		this.seqArticle = seqArticle;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getPostingDate() {
		return postingDate;
	}
	public void setPostingDate(String postingDate) {
		this.postingDate = postingDate;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getReadCount() {
		return readCount;
	}
	public void setReadCount(String readCount) {
		this.readCount = readCount;
	}
	public String getFileSrc() {
		return fileSrc;
	}
	public void setFileSrc(String fileSrc) {
		this.fileSrc = fileSrc;
	}
	public String getBoardCateNum() {
		return boardCateNum;
	}
	public void setBoardCateNum(String boardCateNum) {
		this.boardCateNum = boardCateNum;
	}
	/*
	 public String getBoardCateName() {
		return boardCateName;
	}
	public void setBoardCateName(String boardCateName) {
		this.boardCateName = boardCateName;
	}
	*/	
}