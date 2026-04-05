USE library_db;
CREATE TABLE admin (
    admin_id VARCHAR(20) PRIMARY KEY,
    password VARCHAR(50) NOT NULL
);
INSERT INTO admin VALUES ('admin1', 'admin123');
SELECT * FROM admin;
CREATE TABLE librarian (
    librarian_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(50),
    password VARCHAR(50) NOT NULL
);
INSERT INTO librarian VALUES ('lib101', 'Ramesh', 'lib123');
SELECT * FROM librarian;
CREATE TABLE student (
    roll_no VARCHAR(20) PRIMARY KEY,
    name VARCHAR(50),
    course VARCHAR(50),
    password VARCHAR(50) NOT NULL
);
INSERT INTO student VALUES ('22AIM01', 'Priya', 'BCA', 'stu123');
SELECT * FROM student;
CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    price DOUBLE,
    quantity INT
);
INSERT INTO books (title, author, price, quantity)
VALUES ('Java Programming', 'James Gosling', 450.00, 10);
SELECT * FROM books;
USE library_db;
USE library_db;
CREATE TABLE borrowed_books (
    roll_no VARCHAR(20),
    book_id INT,
    taken_date DATE,
    return_date DATE,
    PRIMARY KEY (roll_no, book_id),
    FOREIGN KEY (roll_no) REFERENCES student(roll_no),
    FOREIGN KEY (book_id) REFERENCES books(book_id)
);
INSERT INTO borrowed_books (roll_no, book_id, taken_date, return_date)
VALUES ('22AIM01', 1, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY));
SELECT * FROM student;