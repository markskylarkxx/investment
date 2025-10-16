package com.neptune.cba.Investment.Pojo;

public class EmployeeDetails {
    public String authType;
    public String supervisorPhone;
    public String supervisorEmail;
    public String supervisorId;
    public double debitLimit;
    public double creditLimit;
    public double ledgerLimit;

    public boolean canForceDebt;

    public boolean hasPostingRight;



    public EmployeeDetails(
            String authType,
            String supervisorPhone,
            String supervisorEmail,
            String supervisorId,
            double debitLimit,
            double creditLimit,
            double ledgerLimit,
            boolean canForceDebt,
            boolean hasPostingRight
            ) {
        this.authType = authType;
        this.supervisorPhone = supervisorPhone;
        this.supervisorEmail = supervisorEmail;
        this.supervisorId = supervisorId;
        this.debitLimit = debitLimit;
        this.creditLimit = creditLimit;
        this.ledgerLimit = ledgerLimit;
        this.canForceDebt = canForceDebt;
        this.hasPostingRight = hasPostingRight;
    }
}

