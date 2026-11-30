CREATE TABLE IF NOT EXISTS Customer (
    customerId INT AUTO_INCREMENT PRIMARY KEY,
    firstName VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    address VARCHAR(100),
    phoneNumber VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS Account (
    accountNumber VARCHAR(20) PRIMARY KEY,
    balance DOUBLE NOT NULL,
    branch VARCHAR(50),
    customerId INT,
    accountType VARCHAR(20) NOT NULL,
    companyName VARCHAR(100),
    companyAddress VARCHAR(100),
    FOREIGN KEY (customerId) REFERENCES Customer(customerId)
);

CREATE TABLE IF NOT EXISTS `Transaction` (
    transactionId INT AUTO_INCREMENT PRIMARY KEY,
    accountNumber VARCHAR(20),
    amount DOUBLE NOT NULL,
    transactionType VARCHAR(20) NOT NULL,
    transactionDate DATE,
    FOREIGN KEY (accountNumber) REFERENCES Account(accountNumber)
);