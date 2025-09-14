
select
	rank() over(order by sub.rent_cnt desc) "랭크",
	sub.serial_no "일련번호",
	sub.title "타이틀",
	sub.author "저자",
	sub.publisher "출판사",
	sub.b_group "분류",
	sub.rent_cnt "대여 횟수"
from
	(
		select
			book.serial_no serial_no,
			book.title title,
			book.author author,
			book.publisher publisher,
			book.b_group b_group,
			count(*) rent_cnt
		from
			book, 
			book_rent rent
		where
			book.serial_no = rent.serial_no
			and rent.state = 3
			and book.b_group = '&b_group'
			and (rent.proc_date between trunc(sysdate, 'MM') and last_day(sysdate)) -- �Ѵް�..
		group by
			book.serial_no, book.title, book.author, book.publisher, book.b_group,
			rent.serial_no
	) sub
where
	rownum <= 25
/
