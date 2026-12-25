# Write your MySQL query statement below
select firstName,lastName,city,state
from Person as P
Left join Address as A
on p.PersonId=A.PersonId;