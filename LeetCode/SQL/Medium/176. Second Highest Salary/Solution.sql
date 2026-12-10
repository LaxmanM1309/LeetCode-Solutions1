# Write your MySQL query statement below
Select salary as SecondHighestSalary
from Employee
order by salary DESC
limit 1
offset 1;