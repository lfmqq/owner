alter table sys_user
    change column password_hash password varchar(64) not null;

update sys_user
set password = 'admin123'
where username = 'admin';
