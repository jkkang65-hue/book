
create table member(
	id varchar2(15),		-- 아이디
	pass varchar2(15),		-- 비밀번호
	name varchar2(20),		-- 이름
	email varchar2(30),		-- 이메일
	sent number,			-- 이메일 수신여부(booleen)
	ph number,				-- 연락처
	gender number,			-- 성별(booleen)
	birth date				-- 생년월일
	address varchar2(50),	-- 주소
	admin number			-- 운영진여부(booleen)
	
	
); commit;

