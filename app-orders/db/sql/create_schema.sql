CREATE SCHEMA IF NOT EXISTS pizzeria;

CREATE TABLE pizzeria.orders (
                                 id UUID PRIMARY KEY,
                                 customer_name VARCHAR(100) NOT NULL,
                                 address VARCHAR(255) NOT NULL,
                                 status VARCHAR(30) NOT NULL,
                                 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE pizzeria.order_items (
                                      id BIGSERIAL PRIMARY KEY,
                                      order_id UUID NOT NULL,
                                      pizza_name VARCHAR(100) NOT NULL,
                                      pizza_size VARCHAR(20) NOT NULL,
                                      quantity INTEGER NOT NULL CHECK (quantity > 0),

                                      CONSTRAINT fk_order
                                          FOREIGN KEY (order_id)
                                              REFERENCES pizzeria.orders(id)
                                              ON DELETE CASCADE
);

CREATE INDEX idx_orders_status
    ON pizzeria.orders(status);

CREATE INDEX idx_orders_created_at
    ON pizzeria.orders(created_at);

CREATE INDEX idx_order_items_order_id
    ON pizzeria.order_items(order_id);