drop table if exists board CASCADE;
CREATE TABLE board
(
    id bigint PRIMARY KEY,
    author varchar(255) ,
    title varchar(255),
    content varchar(255),
);