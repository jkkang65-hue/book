create table book(
	serial_no varchar2(10)
		constraint c_book_pk primary key,
	title varchar2(40)
		constraint c_book_title_nn not null,
	author varchar2(20)
		constraint c_book_author_nn not null,
	publisher varchar2(20)
		constraint c_book_publisher_nn not null,
	b_group varchar2(40),
	press_date date,
	entrada date
)
/
