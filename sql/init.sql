create table yupi.user_info
(
    username     varchar(256)                       null comment '用户昵称',
    id           bigint auto_increment comment 'id'
        primary key,
    userAccount  varchar(256)                       null comment '帐号',
    avatarUrl    varchar(1024)                      null comment '用户头像',
    gender       tinyint                            null comment '性别',
    userPassword varchar(512)                       not null comment '密码',
    phone        varchar(128)                       null comment '电话',
    email        varchar(512)                       null comment '邮箱',
    userStatus   int      default 0                 not null comment '状态 0 - 正常',
    createTime   datetime default CURRENT_TIMESTAMP null comment '创建时间',
    updateTime   datetime default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    isDelete     tinyint  default 0                 not null comment '是否删除',
    role         int      default 0                 null comment '0 - 普通用户, 1 - 管理员, 2 - 充VIP'
)
    comment '用户';

INSERT INTO yupi.user_info (username, id, userAccount, avatarUrl, gender, userPassword, phone, email, userStatus, createTime, updateTime, isDelete, role) VALUES ('dogyupi', 1, 'dogyupi', null, null, 'b03d227f78c0c79334fca76e7b8eb46a', null, null, 0, '2026-04-12 04:02:09', '2026-04-12 06:26:59', 0, 0);
INSERT INTO yupi.user_info (username, id, userAccount, avatarUrl, gender, userPassword, phone, email, userStatus, createTime, updateTime, isDelete, role) VALUES ('dogPeng', 2, 'aaa123456', '', 0, 'xxx', '123', '', 0, '2026-05-21 00:28:55', '2026-05-21 00:28:55', 0, 0);
