INSERT INTO users (id, name, email, password, role)
VALUES (1, 'Admin', 'admin@gmail.com', 'Admin@123', 'ADMIN')
ON DUPLICATE KEY UPDATE email = email;
