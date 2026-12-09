# Write your MySQL query statement below
Select e2.name
from Employee e1 JOIN Employee e2
on e1.managerId = e2.id
GROUP BY e1.managerId
HAVING count(*) >= 5;