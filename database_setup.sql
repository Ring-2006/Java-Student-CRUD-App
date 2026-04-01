-- 1. Create the database (also called a schema)
CREATE DATABASE IF NOT EXISTS StudentDB;

-- 2. Tell MySQL we want to use this specific database
USE StudentDB;

-- 3. Create the table with at least 5 meaningful attributes
CREATE TABLE IF NOT EXISTS Students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    gpa DECIMAL(3, 2)
);

-- 4. Insert some sample data 
INSERT INTO Students (first_name, last_name, email, course, gpa) 
VALUES 
('John', 'Doe', 'john.doe@email.com', 'Computer Science', 3.80),
('Jane', 'Smith', 'jane.smith@email.com', 'Information Technology', 3.95),
('Michael', 'Johnson', 'mike.j@email.com', 'Software Engineering', 3.40);

-- 5. Verify the data was inserted 
SELECT * FROM Students;