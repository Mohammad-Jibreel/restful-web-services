insert into user_details (id,birth_date,name) values (10001,current_date(),'mohammad');
insert into user_details (id,birth_date,name) values (10002,current_date(),'ahmad');
insert into user_details (id,birth_date,name) values (10003,current_date(),'emad');

insert into post (id,description,user_id) values (2001,'post test',10001);
insert into post (id,description,user_id) values (2002,'post test',10001);
insert into post (id,description,user_id) values (2003,'post test',10002);