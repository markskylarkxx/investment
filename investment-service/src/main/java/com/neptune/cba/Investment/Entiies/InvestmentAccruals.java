package com.neptune.cba.Investment.Entiies;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.io.Serializable;
import java.util.Date;
@Entity
@Getter
@Setter
public class InvestmentAccruals implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private String productCode;
    private String tdaccount;
    private String account;
    private Date trandate ;
    private Date valuedate ;

}
