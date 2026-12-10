# Write your MySQL query statement below
Select customer_ID
from Customer 
group by customer_id
having COUNT(DISTINCT product_key) = 
(Select COUNT(*) product_key FROM PRODUCT);