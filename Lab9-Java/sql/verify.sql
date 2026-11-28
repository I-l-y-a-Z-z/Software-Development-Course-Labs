USE lab9;

-- Replace 1 with the order ID printed by the program.
SET @order_id = 1;

SELECT * FROM orders WHERE order_id = @order_id;
SELECT * FROM order_details WHERE order_id = @order_id;
