CREATE TABLE productos (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           nombre VARCHAR(100) UNIQUE NOT NULL,
                           precio DECIMAL(10,2) NOT NULL,
                           stock INT NOT NULL
);
