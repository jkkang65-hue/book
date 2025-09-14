select
	rank() over(order by sub.rent_cnt desc) "랭크",
	sub.serial_no "일련번호",
	sub.title "타이틀",
	sub.rent_cnt "대여 횟수"
from
	(
		select
			book.serial_no serial_no,
			book.title title,
			count(*) rent_cnt
		from
			book, 
			book_rent rent
		where
			book.serial_no = rent.serial_no
			and rent.state = 3
			and rent.proc_date between to_date('&start_date', 'yyyy/mm/dd') and to_date('&end_Date', 'yyyy/mm/dd')
		group by
			book.serial_no, book.title, book.author, book.publisher, book.b_group,
			rent.serial_no
	) sub
where
	rownum <= 25
/
