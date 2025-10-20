package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;
import java.io.Serializable;
@Entity
public class DisburstRequest implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private String settlement_account;
    private String td_account;
    private String customer_id;
    private boolean isechannel;

    @Enumerated(EnumType.STRING)
    private Status status;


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

    public String getTd_account() {
        return td_account;
    }

    public void setTd_account(String td_account) {
        this.td_account = td_account;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public boolean isIsechannel() {
        return isechannel;
    }

    public void setIsechannel(boolean isechannel) {
        this.isechannel = isechannel;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public enum Status {
        INIT, PROCESS, APPROVED;
    }
}
