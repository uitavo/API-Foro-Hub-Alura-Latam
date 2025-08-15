create table topicos (
    id bigint not null auto_increment,
    titulo varchar(100) not null unique,
    mensaje varchar(255) not null unique,
    fechaDeCreacion date not null,
    estado varchar(12) not null,
    autor varchar(100) not null,
    curso varchar(100) not null,

    primary key(id)


);