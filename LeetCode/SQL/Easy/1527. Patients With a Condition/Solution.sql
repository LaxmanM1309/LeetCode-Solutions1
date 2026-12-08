# Write your MySQL query statement below
select * from Patients
where conditions LIKE "diab1%"
or
conditions LIKE "% diab1%";
