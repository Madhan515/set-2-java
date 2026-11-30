create  database  company_db;

use company_db;

create table emplooyee(
	employee_id	INT primary key,
	employee_name	VARCHAR(100),
	designation	VARCHAR(100),
	department	VARCHAR(100),
	salary	DOUBLE
);

insert into emplooyee values (101,'Madhan','Software','IT',125000),
(102,'Kishore','Developer','IT',200000);

select * from emplooyee where salary >= 30000;

delete from emplooyee where employee_id = 101;

select * from emplooyee; 