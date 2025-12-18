INSERT INTO t_team(name)
VALUES ('HR'), ('Manager'),('IT');

INSERT INTO t_technology(code,name)
VALUES
    ('JAVA','JAVA'),
    ('SQL','Database SQL'),
    ('RCT','REACT');

INSERT INTO t_employee(name,age,team_id,email,password,role)
VALUES
    ('Dan',20,1,'dan@gmail.com','123','ROLE_USER'),
    ('Den',21,2,'den@gmail.com','123','ROLE_USER'),
    ('Bob',19,3,'bob@gmail.com','123','ROLE_USER');

INSERT INTO t_employee_technologies(employee_id,technology_id)
VALUES
    (1,1),
    (1,2),
    (2,3),
    (3,3);

INSERT INTO t_permission (name) VALUES ('ROLE_USER');
INSERT INTO t_permission (name) VALUES ('ROLE_ADMIN');