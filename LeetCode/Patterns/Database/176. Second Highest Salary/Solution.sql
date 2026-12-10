# Write your MySQL query statement below
Select(
    Select MAX(Salary)
    from Employee
    where Salary < (Select Max(Salary) from employee)
)
as SecondHighestSalary;