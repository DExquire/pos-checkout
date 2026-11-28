create table products (
    id       bigserial primary key,
    name     varchar(120),
    category varchar(60),
    price    numeric(12, 2)
);

create table sales (
    id             bigserial primary key,
    created_at     timestamp,
    total          numeric(12, 2),
    payment_method varchar(30)
);

create table sale_items (
    sale_id     bigint not null references sales (id) on delete cascade,
    product_id  bigint,
    name        varchar(120),
    unit_price  numeric(12, 2),
    quantity    integer,
    line_total  numeric(12, 2)
);

create index idx_sale_items_sale on sale_items (sale_id);
