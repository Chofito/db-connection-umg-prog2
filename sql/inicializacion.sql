CREATE TABLE customers (
  customer_id    NUMBER PRIMARY KEY,
  full_name      VARCHAR2(100),
  email          VARCHAR2(120),
  created_at     DATE DEFAULT SYSDATE
);

CREATE TABLE products (
  product_id     NUMBER PRIMARY KEY,
  name           VARCHAR2(100),
  price          NUMBER(10,2),
  active         CHAR(1) DEFAULT 'Y'
);

CREATE TABLE orders (
  order_id       NUMBER PRIMARY KEY,
  customer_id    NUMBER,
  order_date     DATE,
  CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
  order_id       NUMBER,
  line_no        NUMBER,
  product_id     NUMBER,
  qty            NUMBER(10,2),
  unit_price     NUMBER(10,2),
  CONSTRAINT pk_order_items
    PRIMARY KEY (order_id, line_no),
  CONSTRAINT fk_order_items_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id),
  CONSTRAINT fk_order_items_product
    FOREIGN KEY (product_id)
    REFERENCES products(product_id)
);

commit;
