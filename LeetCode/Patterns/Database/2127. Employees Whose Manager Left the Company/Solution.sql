# Write your MySQL query statement below
Select
    e.employee_id
from Employees e
where salary < 30000
    AND e.manager_id IS NOT NULL
    AND NOT EXISTS
    (
        SELECT 1 
        FROM employees m
        WHERE m.employee_id = e.manager_id
    )
order by e.employee_id;