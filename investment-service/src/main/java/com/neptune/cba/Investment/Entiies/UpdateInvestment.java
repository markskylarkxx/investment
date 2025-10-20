package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;
import java.io.Serializable;
@Entity
public class UpdateInvestment  implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String freq;
    private String settlement_account;
    private String tdAccount;

    @Enumerated(EnumType.STRING)
    private Investment.Status status;

    public String getFreq() {
        return freq;
    }

    public void setFreq(String freq) {
        this.freq = freq;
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
