IF DB_ID('MortgageHub') IS NULL
    CREATE DATABASE MortgageHub;
GO
USE MortgageHub;
GO
CREATE SCHEMA auth;        GO
CREATE SCHEMA config;      GO
CREATE SCHEMA loan;        GO
CREATE SCHEMA integration; GO
CREATE SCHEMA audit;       GO