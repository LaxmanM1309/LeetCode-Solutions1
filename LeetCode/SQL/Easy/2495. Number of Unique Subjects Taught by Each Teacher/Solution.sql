# Write your MySQL query statement below
Select DISTiNCT teacher_id , count(DISTINCT subject_id) as cnt
from Teacher
group by teacher_id
order by teacher_id;