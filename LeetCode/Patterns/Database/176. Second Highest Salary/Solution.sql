# Write your MySQL query statement below
Select(
    Select Distinct Salary
    from employee
    order by salary DESC
    LIMIT 1 OFFSET 1
) as SecondHighestSalary