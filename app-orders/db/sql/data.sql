INSERT INTO pizzeria.orders
(id, customer_name, address, status, created_at)
VALUES
    (
        '11111111-1111-1111-1111-111111111111',
        'Samuel Garcia',
        'Calle Mayor 10, Madrid',
        'RECEIVED',
        NOW()
    );

INSERT INTO pizzeria.order_items
(order_id, pizza_name, pizza_size, quantity)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'Margarita', 'MEDIUM', 2),
    ('11111111-1111-1111-1111-111111111111', 'Barbacoa', 'LARGE', 1);