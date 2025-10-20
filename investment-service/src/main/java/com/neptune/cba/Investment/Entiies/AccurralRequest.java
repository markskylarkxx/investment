package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
public class AccurralRequest  implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;

    private String eod;

    private boolean isEom;


    @Enumerated(EnumType.STRING)
    private Status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getEod() {
        return eod;
    }

    public void setEod(String eod) {
        this.eod = eod;
    }

    public boolean isEom() {
        return isEom;
    }

    public void setEom(boolean eom) {
        isEom = eom;
    }

    public enum Status {
        INIT, PROCESS, APPROVED, ERROR;
    }
}
