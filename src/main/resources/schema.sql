DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;

create table if not exists orders (
    id Bigint primary key,
    user_id int not null,
    order_date timestamp,
    version int DEFAULT 0,
    created_at timestamp default current_timestamp,
    updated_at timestamp default current_timestamp
);



create table if not exists order_items
(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id   BIGINT not null,
    product_id int    not null,
    quantity   int    not null,

    foreign key (order_id) REFERENCES orders (id) on delete cascade

    --index idx_order_id (order_id),
    --index idx_product_id (product_id)
);



create index if not exists idx_order_id on order_items (order_id);
create index if not exists  idx_product_id on order_items (product_id);


