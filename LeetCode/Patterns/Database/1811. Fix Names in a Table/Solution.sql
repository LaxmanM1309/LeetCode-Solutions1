# Write your MySQL query statement below
Select
user_id , 
CONCAT(upper(substring(name,1,1)), lower(substring(name,2))) AS name
from users
order by user_id;