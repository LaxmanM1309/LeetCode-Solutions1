# Write your MySQL query statement below
Select class

from courses
HAVING COUNT(class) > 4;