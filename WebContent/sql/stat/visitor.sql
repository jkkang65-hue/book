-- 특정 IP에서 사이트에 접속하면 접속 날짜와  IP를 저장한다.
-- 1 시간 내에 같은 IP에서 재접속이 일어나면 방문자 수는 증가하지 않도록 할 예정.

create table visitor(
	ipaddr varchar2(15),
	access_date date
)
/
