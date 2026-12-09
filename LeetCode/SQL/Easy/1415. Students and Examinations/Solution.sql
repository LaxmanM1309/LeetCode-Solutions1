select stu.student_id , stu.student_name , 
    sub.subject_name , count(ex.student_id) AS attended_exams
from Students stu CROSS JOIN Subjects sub
    LEFT JOIN Examinations ex
on stu.student_id = ex.student_id AND
   sub.subject_name = ex.subject_name 
group by stu.student_id , sub.subject_name 
order by stu.student_id , sub.subject_name ;