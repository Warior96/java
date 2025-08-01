CREATE TABLE authors (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    firstname VARCHAR(100),
    lastname VARCHAR(100),
    email VARCHAR(100)
);

CREATE TABLE posts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    body VARCHAR(200) NOT NULL,
    publish_date CHAR(8),  -- YYYYMMDD
    author_id BIGINT,
    FOREIGN KEY (author_id) REFERENCES authors(id)
    );

CREATE TABLE comments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL,
    body VARCHAR(200) NOT NULL,
    date CHAR(8),  -- YYYYMMDD
    post_id BIGINT,
    FOREIGN KEY (post_id) REFERENCES posts(id)
    );