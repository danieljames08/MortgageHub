package com.mortgagehub.product.entity;

import java.math.BigDecimal;
import java.util.UUID;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * ENTITY: a Java class mapped to one database table (loan.Product from Day 2).
 *
 * Every @Column name below must match the real column name EXACTLY, because we
 * switched off Spring's snake_case renaming in application.yml.
 *
 * Why a no-argument constructor? JPA/Hibernate creates objects by reflection, so it
 * needs one (protected is enough). It is also what makes this class a classic POJO/bean.
 */
@Entity
@Table(name = "Product", schema = "loan")
public class Product {

    // UNIQUEIDENTIFIER in SQL Server. Hibernate generates the UUID in Java before the INSERT.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ProductId")
    private UUID id;

    // @Nationalized = NVARCHAR (Unicode). Without it Hibernate expects VARCHAR, and
    // ddl-auto=validate fails with "found [nvarchar], expecting [varchar]". Day 2 lesson in action.
    @Nationalized
    @Column(name = "Name", nullable = false, length = 100)
    private String name;

    // DECIMAL(5,2): exact money/rate type, so BigDecimal in Java (never double).
    @Column(name = "InterestRate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    // BIT in SQL Server. The column has DEFAULT 1, but Hibernate always sends a value,
    // so the default is mirrored here.
    @Column(name = "IsActive", nullable = false)
    private boolean active = true;

    protected Product() {
        // required by JPA
    }

    public Product(String name, BigDecimal interestRate) {
        this.name = name;
        this.interestRate = interestRate;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }
}
