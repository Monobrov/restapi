--liquibase formatted sql

--changeset pon:1
--preconditions onFail:HALT
--precondition-table-exists table:users
--comment: Создание таблиц


CREATE TABLE IF NOT EXISTS tasks
(
    id          UUID PRIMARY KEY,
    user_id     VARCHAR,
    title       VARCHAR,
    created     TIMESTAMP,
    target      TIMESTAMP,
    is_finished BOOLEAN,
    is_deleted  BOOLEAN
);


CREATE TABLE IF NOT EXISTS users
(
    id    UUID PRIMARY KEY,
    login VARCHAR NOT NULL
);


CREATE TABLE IF NOT EXISTS notifications
(
    id      UUID PRIMARY KEY,
    user_id VARCHAR,
    message TEXT,
    is_new  BOOLEAN
);