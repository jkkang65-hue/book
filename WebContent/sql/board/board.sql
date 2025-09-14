drop table board ;
CREATE table BOARD (
    BOARD_CATE_NUM NUMBER default 0,
    BOARD_CATE_NAME VARCHAR2(20 ) default 'NULL' ,
    constraint BOARD_PK primary key( BOARD_CATE_NUM)
);

insert into BOARD
values(1, '공지사항' );

insert into BOARD
values(2, '자유게시판' );

drop sequence SEQ_ARTICLE;
CREATE SEQUENCE SEQ_ARTICLE
START WITH 1
INCREMENT BY 1 ;

drop table ARTICLE ;
create table ARTICLE (
    SEQ_ARTICLE NUMBER default 0,
    ID VARCHAR2( 15 ) default 'NULL' ,
    TITLE VARCHAR2( 200 ) default 'NULL' ,
    CONTENT VARCHAR2( 2000 ) default 'NULL' ,
    POSTING_DATE DATE default sysdate,     
    CATEGORY VARCHAR2(20 ) default 'NULL' ,
    READ_COUNT NUMBER default 0,
    FILE_SRC VARCHAR2( 200 ) default 'NULL' ,
    BOARD_CATE_NUM NUMBER default 0,
    constraint ARTICLE_PK primary key( SEQ_ARTICLE),
    constraint ARTICLE_ID_FK foreign key (ID)
    references MEMBER(ID),
    constraint ARTICLE_FK_BOARD foreign key( BOARD_CATE_NUM)
    references BOARD(BOARD_CATE_NUM )
);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC111' , '청산별곡', '살어리 살어리랏다. / 청산(靑山)애 살어리랏다.' , '2015-06-26', '고전문학', '10' , 'C:\Users\공지사항\고전문학' , 1);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC112' , '사미인곡', '엊그제 님을 뫼셔 廣寒殿(광한전)의 올낫더니 / 그 더ㄷㆎ 엇디ㅎㆍ야 下界(하계)에 ㄴㆍ려오니' , '2015-06-26', '고전문학' , '13', 'C:\Users\공지사항\고전문학', 1);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC113' , '동백꽃', '나는 눈물을 우선 씻고 뭘 안 그러는지 명색도 모르건만' , '2015-06-26', '현대문학', '5' , 'C:\Users\공지사항\현대문학' , 1);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC113' , '중2병의 뜻', '중학교 2학년 나이 또래의 청소년들이 사춘기 자아 형성 과정에서 겪는 혼란이나 불만과 같은 심리적 상태, 또는 그로 말미암은 반항과 일탈 행위를 일컫는다.' , '2015-06-26', '상식', '10' , 'C:\Users\자유게시판\상식' , 2);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC114' , '사미인곡', '중학교 2학년 나이 또래의 청소년들이 사춘기 자아 형성 과정에서 겪는 혼란이나 불만과 같은 심리적 상태, 또는 그로 말미암은 반항과 일탈 행위를 일컫는다.' , '2015-06-26', '상식', '15' , 'C:\Users\자유게시판\상식' , 2);
 
insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC115' , '훈민정음해례본' , '나랏말싸미 듕귁에 달아 / 문자와로 서르 사맛디 아니할쎄', '2015-06-26', '상식' , '20', 'C:\Users\자유게시판\상식' , 2);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC116' , '오감도(烏瞰圖)' , '13인의아해(兒孩)가도로로질주하오. / (길은막다른골목이적당하오)', '2015-06-26',   '현대시', '13', 'C:\Users\공지사항\현대시', 1);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC116' , '빈집', '장님처럼 나 이제 더듬거리며 문을 잠그네 / 가엾은 내 사랑 빈집에 갇혔네', '2015-06-26', '현대시' , '25', 'C:\Users\공지사항\현대시' , 1);
 
insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC117' , '그리스 협상 막판 충돌...디폴트 우려 고조', '유럽은 물론 세계가 주목하고 있는 그리스 구제금융 협상이 부채 상환 시한을 이틀 앞두고 파국을 맞았습니다.', '2015-06-27', '시사' , '30', 'C:\Users\자유게시판\시사', 2);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC118' , '모란이 피기까지는 ', '모란이 피기까지는, 나는 아직 나의 봄을 기다리고 있을 테요.', '2015-06-27', '현대시' , '25', 'C:\Users\공지사항\현대시' , 2);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC119' , '유승민 사퇴 압박…축출이냐 사수냐, 친박-비박 29일부터 정면충돌 ' , '유승민 원내대표의 사퇴와 사수를 놓고 친박(친 박근혜)과 비박간의 정면 충돌이 임박했다. ', '2015-06-28', '시사' , '25', 'C:\Users\자유게시판\시사', 2);

insert into ARTICLE (SEQ_ARTICLE , ID, TITLE, CONTENT, POSTING_DATE, CATEGORY, READ_COUNT, FILE_SRC , BOARD_CATE_NUM)
values(SEQ_ARTICLE.nextval, 'ABC120' , '시문학파', '시전문지 《시문학(詩文學)》을 중심으로 순수시 운동을 주도하였던 시인들.', '2015-06-28', '상식' , '25', 'C:\Users\자유게시판\상식' , 2);

 