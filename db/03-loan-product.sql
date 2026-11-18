USE MortgageHub;
GO

IF OBJECT_ID('loan.Product', 'U') IS NULL
CREATE TABLE loan.Product (
    ProductId    UNIQUEIDENTIFIER NOT NULL
                 CONSTRAINT PK_Product PRIMARY KEY
                 CONSTRAINT DF_Product_Id DEFAULT NEWID(),
    Name         NVARCHAR(100) NOT NULL
                 CONSTRAINT UQ_Product_Name UNIQUE,
    InterestRate DECIMAL(5,2)  NOT NULL,
    IsActive     BIT           NOT NULL
                 CONSTRAINT DF_Product_IsActive DEFAULT 1
);
GO

INSERT INTO loan.Product (Name, InterestRate)
SELECT v.Name, v.InterestRate
FROM (VALUES (N'Vehicle Loan', 2.25),
             (N'Personal Loan', 12.25)) AS v (Name, InterestRate)
WHERE NOT EXISTS (SELECT 1 FROM loan.Product p WHERE p.Name = v.Name);
GO

SELECT * FROM loan.Product;
GO