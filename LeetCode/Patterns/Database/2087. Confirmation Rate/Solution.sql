# Write your MySQL query statement below
Select s.user_id , 
ROUND(AVG(IF(c.action = "CONFIRMED", 1 , 0)),2) AS confirmation_rate 
from Signups s LEFT JOIN Confirmations c
on s.user_id = c.user_id
group by s.user_id;