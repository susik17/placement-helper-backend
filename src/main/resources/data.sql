insert into users(id,name,email,password,role,year,branch,college)
values (1,'Rahul Kumar','rahul@student.edu','$2a$10$rIqgZ1lYB6w80Xx1cMhC6egE.9yX91bB9pZ3S0lqZm','STUDENT','4th Year','CSE','IIT'),
       (2,'Priya Sharma','priya@senior.com','$2a$10$rIqgZ1lYB6w80Xx1cMhC6egE.9yX91bB9pZ3S0lqZm','SENIOR',null,null,'IIT');

insert into questions(id,title,description,tags,status,student_id)
values (1,'How to prepare for Google interviews?','Long text ...','google,interview,prep','pending',1);
