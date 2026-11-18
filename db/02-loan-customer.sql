USE MortgageHub;
GO
CREATE TABLE loan.Customer (
    CustomerId   INT IDENTITY(1,1) CONSTRAINT PK_Customer PRIMARY KEY,
    FirstName    NVARCHAR(100) NOT NULL,
    LastName     NVARCHAR(100) NOT NULL,
    Email        NVARCHAR(255) NOT NULL CONSTRAINT UQ_Customer_Email UNIQUE,
    CreatedAtUtc DATETIME2(0)  NOT NULL CONSTRAINT DF_Customer_Created DEFAULT SYSUTCDATETIME()
);
GO
INSERT INTO loan.Customer (FirstName, LastName, Email)
VALUES (N'Asha', N'Rao', N'asha@example.com'),
       (N'Ravi', N'Kumar', N'ravi@example.com');
GO
SELECT * FROM loan.Customer;