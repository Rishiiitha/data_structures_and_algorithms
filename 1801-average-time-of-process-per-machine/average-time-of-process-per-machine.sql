select a1.machine_id, round(sum(a1.timestamp - a2.timestamp)*2/(select count(process_id)
from activity where machine_id=a1.machine_id group by machine_id),3) as processing_time 
from activity as a1 left join 
activity as a2 
on a1.machine_id = a2.machine_id && a1.process_id = a2.process_id && a1.activity_type='end' group by machine_id;
#