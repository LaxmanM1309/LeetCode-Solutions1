# Write your MySQL query statement below
-- Select e2.name
-- from Employee e1 JOIN Employee e2
-- on e1.managerId = e2.id
-- GROUP BY e1.managerId
-- HAVING count(*) >= 5;

# Write your MySQL query statement below
Select e1.name
from Employee e1 JOIN Employee e2
on e1.id = e2.managerId
GROUP BY e2.managerId
HAVING count(e2.managerId) > 4;