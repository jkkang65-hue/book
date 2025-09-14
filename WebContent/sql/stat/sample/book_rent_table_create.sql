create table book_rent(
	serial_no varchar2(10)
		constraint c_book_rent_serial_no_fk references book(serial_no),
	proc_date date
		constraint c_book_rent_rent_date_nn not null,
	state number(1)
		constraint c_book_rent_rent_type_nn not null
		constraint c_book_rent_rent_type_ck check(state in (1, 2, 3)),
	user_id varchar2(20)
		constraint c_book_rent_user_id_fk references users(user_id)
);
