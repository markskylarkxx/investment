package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.util.Date;

@Entity
public class TerminateRequest  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customer_id;
    private String settlement_account;
    private String td_account;

    private boolean isechannel;

    @Enumerated(EnumType.STRING)
    private Investment.Status status;

    @CreationTimestamp
    private Date trandate ;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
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

    public Investment.Status getStatus() {
        return status;
    }

    public void setStatus(Investment.Status status) {
        this.status = status;
    }

    public Date getTrandate() {
        return trandate;
    }

    public void setTrandate(Date trandate) {
        this.trandate = trandate;
    }

    public boolean isIsechannel() {
        return isechannel;
    }

    public void setIsechannel(boolean isechannel) {
        this.isechannel = isechannel;
    }
}
