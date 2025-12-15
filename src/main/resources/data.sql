
create table table_one(
    id_one varchar(100) not null,
    id_two varchar(100) not null,
    id_three varchar(100) not null,
    text_one varchar(100),
    text_two varchar(100),
    table_two_id varchar(100),
    primary key (id_one, id_two, id_three) --,
--    foreign key (table_two_id) references table_two(id_one)
);

create table table_two(
    id_one varchar(100) not null,
    text_two varchar(100),
    primary key (id_one) --,
--    foreign key (id_one) references table_one(table_two_id)
);

ALTER TABLE table_one
    ADD CONSTRAINT fk_table_two_table_one
        FOREIGN KEY (table_two_id) REFERENCES table_two(id_one);