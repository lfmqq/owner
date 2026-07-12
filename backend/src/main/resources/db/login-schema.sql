create table if not exists sys_user (
    id bigint primary key auto_increment,
    username varchar(64) not null,
    password varchar(64) not null,
    nickname varchar(64) not null,
    avatar_url varchar(255) null,
    status tinyint not null default 1,
    last_login_at datetime null,
    created_at datetime not null default current_timestamp,
    updated_at datetime not null default current_timestamp on update current_timestamp,
    unique key uk_sys_user_username (username),
    key idx_sys_user_status (status)
) engine = InnoDB
  default charset = utf8mb4
  collate = utf8mb4_0900_ai_ci
  comment = 'system users';
