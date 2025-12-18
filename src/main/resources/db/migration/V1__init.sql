CREATE TABLE t_team(
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE t_technology(
    id SERIAL PRIMARY KEY,
    code VARCHAR(255),
    name VARCHAR(255) NOT NULL
);

CREATE TABLE t_employee(
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INT,
    team_id INT,
    email VARCHAR(255),
    password VARCHAR(255),
    role VARCHAR(255),
    CONSTRAINT fk_employee_team
                       FOREIGN KEY (team_id) REFERENCES t_team(id)
);

CREATE TABLE t_employee_technologies(
    employee_id INT NOT NULL,
    technology_id INT NOT NULL,
    PRIMARY KEY(employee_id,technology_id),
    CONSTRAINT fk_technology_employee_employee
                                    FOREIGN KEY (employee_id) REFERENCES t_employee(id),
    CONSTRAINT fk_technology_employee_technology
                                    FOREIGN KEY (technology_id) REFERENCES t_technology(id)
);
CREATE TABLE t_permission(
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);
CREATE TABLE t_employee_permissions(
    employee_id INT NOT NULL,
    permission_id INT NOT NULL,
    PRIMARY KEY (employee_id,permission_id),
    CONSTRAINT fk_employee_permission_employee
                                   FOREIGN KEY (employee_id) REFERENCES t_employee(id),
    CONSTRAINT fk_employee_permission_permission
                                   FOREIGN KEY (permission_id) REFERENCES t_permission(id)
)
