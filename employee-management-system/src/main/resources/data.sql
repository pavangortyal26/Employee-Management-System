INSERT INTO roles(name) VALUES ('ROLE_ADMIN');
INSERT INTO roles(name) VALUES ('ROLE_MANAGER');
INSERT INTO roles(name) VALUES ('ROLE_EMPLOYEE');

INSERT INTO users(username, password, enabled) VALUES ('admin', '{noop}admin123', true);
INSERT INTO users(username, password, enabled) VALUES ('manager', '{noop}manager123', true);
INSERT INTO users(username, password, enabled) VALUES ('employee', '{noop}employee123', true);

-- link users to roles (join table user_roles)
INSERT INTO user_roles(user_id, role_id)
  SELECT u.id, r.id FROM users u, roles r WHERE u.username='admin' AND r.name='ROLE_ADMIN';
INSERT INTO user_roles(user_id, role_id)
  SELECT u.id, r.id FROM users u, roles r WHERE u.username='manager' AND r.name='ROLE_MANAGER';
INSERT INTO user_roles(user_id, role_id)
  SELECT u.id, r.id FROM users u, roles r WHERE u.username='employee' AND r.name='ROLE_EMPLOYEE';

-- seed some employees
INSERT INTO employees(name, email, department, salary) VALUES ('John Doe', 'john.doe@example.com', 'Engineering', 85000);
INSERT INTO employees(name, email, department, salary) VALUES ('Jane Smith', 'jane.smith@example.com', 'HR', 65000);
INSERT INTO employees(name, email, department, salary) VALUES ('Ravi Kumar', 'ravi.kumar@example.com', 'Engineering', 90000);
