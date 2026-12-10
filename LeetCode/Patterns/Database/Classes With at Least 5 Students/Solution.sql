# Write your MySQL query statement below
Select class
from courses
GROUP BY CLASS
HAVING COUNT(class) > 4;