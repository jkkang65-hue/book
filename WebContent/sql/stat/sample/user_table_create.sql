create table users(
	user_no# number
		constraint c_users_user_no_pk primary key,
	user_id varchar2(20)
		constraint c_users_user_id_nn not null
		constraint c_users_user_id_uq unique,
	password varchar2(20) default '1234'
		constraint c_users_password_nn not null,
	birth date	
);
