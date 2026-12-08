# Write your MySQL query statement below
select w1.id from weather as w1 join weather as w2  on w1.recordDate =w2.recordDate+ interval 1 day and w1.temperature >w2.temperature;
#select recorddate - 20150100 from weather where id=1;