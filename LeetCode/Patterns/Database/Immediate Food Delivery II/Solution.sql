# Write your MySQL query statement below
Select 
    ROUND(100 * SUM(MIN(order_date) = Min(Customer_pref_delivery_date))OVER() / COUNT(*)OVER(),2) as immediate_percentage
from Delivery
group by customer_id LIMIT 1;