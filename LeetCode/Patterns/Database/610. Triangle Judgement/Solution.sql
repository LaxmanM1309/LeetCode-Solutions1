# Write your MySQL query statement below
Select
     x,y,z,
     if((x + y > z AND
        y + z > x AND
        z + x > x ) , 'Yes' , 'No') as triangle
from Triangle;