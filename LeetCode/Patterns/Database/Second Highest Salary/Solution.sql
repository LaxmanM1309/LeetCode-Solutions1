# Write your MySQL query statement below
Select MAX(salary) as Secondhighestsalary
from Employee
where Salary < (Select max(Distinct salary) from employee);