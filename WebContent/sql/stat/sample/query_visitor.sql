select
	trunc(access_date, 'DD') "날짜",
	count(*) "접속자 수"
from
	visitor
group by
	trunc(access_date, 'DD')
/
