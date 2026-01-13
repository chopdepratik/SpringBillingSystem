CREATE TABLE customer (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(100) NOT NULL,
                          email VARCHAR(100),
                          phone VARCHAR(20)
);

-- ===============================
-- PRODUCT
-- ===============================
CREATE TABLE product (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         name VARCHAR(100) NOT NULL,
                         price DOUBLE NOT NULL,
                         gst_percentage FLOAT NOT NULL,
                         stock_quantity INT NOT NULL
);

-- ===============================
-- INVOICE
-- ===============================
CREATE TABLE invoice (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         invoice_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         customer_id BIGINT,
                         total_amount DOUBLE,
                         total_tax DOUBLE,
                         discount FLOAT,
                         final_amount DOUBLE,
                         CONSTRAINT fk_invoice_customer
                             FOREIGN KEY (customer_id)
                                 REFERENCES customer(id)
);

-- ===============================
-- INVOICE ITEM
-- ===============================
CREATE TABLE invoice_item (
                              id BIGINT PRIMARY KEY AUTO_INCREMENT,
                              invoice_id BIGINT,
                              product_id BIGINT,
                              quantity INT,
                              price DOUBLE,
                              gst_amount DOUBLE,
                              total DOUBLE,

                              CONSTRAINT fk_item_invoice
                                  FOREIGN KEY (invoice_id)
                                      REFERENCES invoice(id),

                              CONSTRAINT fk_item_product
                                  FOREIGN KEY (product_id)
                                      REFERENCES product(id)
);