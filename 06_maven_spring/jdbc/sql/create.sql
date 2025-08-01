create table users (
  id bigint primary key auto_increment,
  name varchar(255) not null,
  age integer not null
);

create table restaurants (
  id bigint primary key auto_increment,
  name varchar(255) not null,
  description text not null,
  user_id bigint not null,
  foreign key (user_id) references users(id)
);