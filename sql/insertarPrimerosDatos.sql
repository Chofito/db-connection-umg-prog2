-- Customers
INSERT INTO customers (customer_id, full_name, email, created_at)
VALUES (1, 'Ana García', 'ana.garcia@example.com', SYSDATE);

INSERT INTO customers (customer_id, full_name, email, created_at)
VALUES (2, 'Luis Pérez', 'luis.perez@example.com', SYSDATE);

INSERT INTO customers (customer_id, full_name, email, created_at)
VALUES (3, 'María López', 'maria.lopez@example.com', SYSDATE);

INSERT INTO customers (customer_id, full_name, email, created_at)
VALUES (4, 'Carlos Hernández', 'carlos.hernandez@example.com', SYSDATE);


-- Products
INSERT INTO products (product_id, name, price, active)
VALUES (101, 'Laptop Lenovo', 7500.00, 'Y');

INSERT INTO products (product_id, name, price, active)
VALUES (102, 'Mouse Logitech', 250.00, 'Y');

INSERT INTO products (product_id, name, price, active)
VALUES (103, 'Teclado Mecánico', 650.00, 'Y');

INSERT INTO products (product_id, name, price, active)
VALUES (104, 'Monitor Samsung 24"', 1800.00, 'Y');

INSERT INTO products (product_id, name, price, active)
VALUES (105, 'Audífonos Sony', 500.00, 'N');


-- Orders
INSERT INTO orders (order_id, customer_id, order_date)
VALUES (1001, 1, DATE '2025-08-01');

INSERT INTO orders (order_id, customer_id, order_date)
VALUES (1002, 2, DATE '2025-08-02');

INSERT INTO orders (order_id, customer_id, order_date)
VALUES (1003, 3, DATE '2025-08-05');

INSERT INTO orders (order_id, customer_id, order_date)
VALUES (1004, 1, DATE '2025-08-10');


-- Order Items
-- Orden 1001 (Ana García)
INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1001, 1, 101, 1, 7500.00);

INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1001, 2, 102, 2, 250.00);

-- Orden 1002 (Luis Pérez)
INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1002, 1, 103, 1, 650.00);

INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1002, 2, 105, 1, 500.00);

-- Orden 1003 (María López)
INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1003, 1, 104, 2, 1800.00);

-- Orden 1004 (Ana García, segunda orden)
INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1004, 1, 102, 1, 250.00);

INSERT INTO order_items (order_id, line_no, product_id, qty, unit_price)
VALUES (1004, 2, 104, 1, 1800.00);

COMMIT;
