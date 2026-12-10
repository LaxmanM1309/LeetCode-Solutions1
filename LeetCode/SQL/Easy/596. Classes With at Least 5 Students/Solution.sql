# Write your MySQL query statement below
Select class
from courses
GROUP BY class
HAVING COUNT(class) > 4;