# Write your MySQL query statement below
Select MAX(num) as num from
(Select num
from MyNumbers
group by num
having COUNT(NUM) = 1) as t;