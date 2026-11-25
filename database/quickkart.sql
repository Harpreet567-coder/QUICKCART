CREATE DATABASE IF NOT EXISTS quickkart;
USE quickkart;

CREATE TABLE IF NOT EXISTS customers (
 customer_id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(80) NOT NULL,
 phone VARCHAR(15) NOT NULL,
 address VARCHAR(200) NOT NULL
);
CREATE TABLE IF NOT EXISTS employees (
 employee_id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(80) NOT NULL,
 phone VARCHAR(15) NOT NULL,
 salary DECIMAL(10,2) NOT NULL,
 role VARCHAR(20) NOT NULL
);
CREATE TABLE IF NOT EXISTS products (
 product_id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100) NOT NULL,
 category VARCHAR(50),
 price DECIMAL(10,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS inventory_bins (
 aisle_no INT NOT NULL,
 bin_no INT NOT NULL,
 product_id INT NOT NULL,
 quantity INT NOT NULL DEFAULT 0,
 PRIMARY KEY(aisle_no,bin_no),
 FOREIGN KEY(product_id) REFERENCES products(product_id)
);
CREATE TABLE IF NOT EXISTS grocery_orders (
 order_id INT PRIMARY KEY AUTO_INCREMENT,
 customer_id INT NOT NULL,
 status VARCHAR(30) NOT NULL,
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY(customer_id) REFERENCES customers(customer_id)
);
CREATE TABLE IF NOT EXISTS order_items (
 order_item_id INT PRIMARY KEY AUTO_INCREMENT,
 order_id INT NOT NULL,
 product_id INT NOT NULL,
 quantity INT NOT NULL,
 unit_price DECIMAL(10,2) NOT NULL,
 FOREIGN KEY(order_id) REFERENCES grocery_orders(order_id),
 FOREIGN KEY(product_id) REFERENCES products(product_id)
);
CREATE TABLE IF NOT EXISTS substitutions (
 substitution_id INT PRIMARY KEY AUTO_INCREMENT,
 original_product_id INT NOT NULL,
 replacement_product_id INT NOT NULL,
 reason VARCHAR(200),
 FOREIGN KEY(original_product_id) REFERENCES products(product_id),
 FOREIGN KEY(replacement_product_id) REFERENCES products(product_id)
);
INSERT INTO customers(name,phone,address)
SELECT 'Aman Sharma','9876500001','Sector 15' WHERE NOT EXISTS (SELECT 1 FROM customers WHERE phone='9876500001');
INSERT INTO customers(name,phone,address)
SELECT 'Simran Kaur','9876500002','Model Town' WHERE NOT EXISTS (SELECT 1 FROM customers WHERE phone='9876500002');
INSERT INTO employees(name,phone,salary,role)
SELECT 'Ravi','9876500011',15000,'PICKER' WHERE NOT EXISTS (SELECT 1 FROM employees WHERE phone='9876500011');
INSERT INTO employees(name,phone,salary,role)
SELECT 'Neha','9876500012',16000,'PICKER' WHERE NOT EXISTS (SELECT 1 FROM employees WHERE phone='9876500012');
INSERT INTO employees(name,phone,salary,role)
SELECT 'Karan','9876500021',18000,'DELIVERY' WHERE NOT EXISTS (SELECT 1 FROM employees WHERE phone='9876500021');
INSERT INTO employees(name,phone,salary,role)
SELECT 'Mehak','9876500022',18000,'DELIVERY' WHERE NOT EXISTS (SELECT 1 FROM employees WHERE phone='9876500022');
INSERT INTO products(name,category,price)
SELECT 'Milk 1L','Dairy',60.00 WHERE NOT EXISTS (SELECT 1 FROM products WHERE name='Milk 1L');
INSERT INTO products(name,category,price)
SELECT 'Bread','Bakery',35.00 WHERE NOT EXISTS (SELECT 1 FROM products WHERE name='Bread');
INSERT INTO products(name,category,price)
SELECT 'Apples 1kg','Fruits',120.00 WHERE NOT EXISTS (SELECT 1 FROM products WHERE name='Apples 1kg');
INSERT INTO products(name,category,price)
SELECT 'Rice 1kg','Staples',75.00 WHERE NOT EXISTS (SELECT 1 FROM products WHERE name='Rice 1kg');
INSERT INTO products(name,category,price)
SELECT 'Eggs 6pc','Dairy',55.00 WHERE NOT EXISTS (SELECT 1 FROM products WHERE name='Eggs 6pc');
INSERT INTO inventory_bins(aisle_no,bin_no,product_id,quantity)
SELECT 1,1,product_id,25 FROM products WHERE name='Milk 1L' AND NOT EXISTS (SELECT 1 FROM inventory_bins WHERE aisle_no=1 AND bin_no=1);
INSERT INTO inventory_bins(aisle_no,bin_no,product_id,quantity)
SELECT 1,2,product_id,18 FROM products WHERE name='Bread' AND NOT EXISTS (SELECT 1 FROM inventory_bins WHERE aisle_no=1 AND bin_no=2);
INSERT INTO inventory_bins(aisle_no,bin_no,product_id,quantity)
SELECT 2,1,product_id,12 FROM products WHERE name='Apples 1kg' AND NOT EXISTS (SELECT 1 FROM inventory_bins WHERE aisle_no=2 AND bin_no=1);
INSERT INTO inventory_bins(aisle_no,bin_no,product_id,quantity)
SELECT 3,1,product_id,30 FROM products WHERE name='Rice 1kg' AND NOT EXISTS (SELECT 1 FROM inventory_bins WHERE aisle_no=3 AND bin_no=1);
INSERT INTO inventory_bins(aisle_no,bin_no,product_id,quantity)
SELECT 1,3,product_id,20 FROM products WHERE name='Eggs 6pc' AND NOT EXISTS (SELECT 1 FROM inventory_bins WHERE aisle_no=1 AND bin_no=3);
