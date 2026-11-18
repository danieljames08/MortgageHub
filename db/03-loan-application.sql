IF OBJECT_ID('loan.Application', 'U') IS NULL
CREATE TABLE loan.Application (
    ApplicationId INT IDENTITY(1,1) CONSTRAINT PK_Application PRIMARY KEY,
    CustomerId    INT NOT NULL
                  CONSTRAINT FK_Application_Customer
                  FOREIGN KEY REFERENCES loan.Customer (CustomerId),
    Amount        DECIMAL(18,2) NOT NULL
                  CONSTRAINT CK_Application_Amount CHECK (Amount > 0),
    InterestRate  DECIMAL(5,2)  NOT NULL,
    Status        NVARCHAR(20)  NOT NULL
                  CONSTRAINT DF_Application_Status DEFAULT N'Draft'
                  CONSTRAINT CK_Application_Status
                  CHECK (Status IN (N'Draft', N'Submitted', N'Approved', N'Rejected')),
    CreatedAtUtc  DATETIME2(0)  NOT NULL
                  CONSTRAINT DF_Application_Created DEFAULT SYSUTCDATETIME()
);
GO

-- Status and CreatedAtUtc are left out, so the defaults fill them
INSERT INTO loan.Application (CustomerId, Amount, InterestRate)
VALUES (1, 5000000.00, 8.50);

INSERT INTO loan.Application (CustomerId, Amount, InterestRate, Status)
VALUES (2, 3200000.00, 9.10, N'Submitted'),
       (3, 7500000.00, 8.75, N'Approved');
GO

SELECT * FROM loan.Application;
GO