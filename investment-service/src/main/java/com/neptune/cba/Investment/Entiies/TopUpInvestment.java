package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
public class TopUpInvestment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private String settlement_account;
    private String tdAccount;
    @Enumerated(EnumType.STRING)
    private Investment.Status status;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSettlement_account() {
        return settlement_account;
    }

    public void setSettlement_account(String settlement_account) {
        this.settlement_account = settlement_account;
    }


    public String getTdAccount() {
        return tdAccount;
    }

    public void setTdAccount(String tdAccount) {
        this.tdAccount = tdAccount;
    }

    public Investment.Status getStatus() {
        return status;
    }

    public void setStatus(Investment.Status status) {
        this.status = status;
    }
}
