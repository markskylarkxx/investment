package com.neptune.cba.Investment.Entiies;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.util.Date;

@Entity
@Setter
@Getter
public class Investment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;
    private String investmentReason;
    @Column(name = "full_name")
    private String fullname;
    private String product_name;
    private String product_code;
    private String pid;
    private String product_terms;
    private String top_up_frequency;
    private String start_date;
    private String maturity_date;
    private String interest_rate;
    private double interest_margin;
    private double amount;
    private double expected_interest;
    private String customerId;

    private double interest_due;
    private String settlementAccount;

    private boolean allowTopup;
    private boolean allow_monthly_interest;
    private boolean isUpfront;
    private double topUpAmount;
    private double per_day;
    private Date nextTopDate;
    private double penalRate;
    private double minDeposit;
    private String branch;
    private String payment_mode;
    private String mandate_option;
    private String clearing_bank;
    private String cheque_no;
    private boolean lockinvestment;
    private boolean isechannel;
    private String rsm;
    private String eid;


    @Enumerated(EnumType.STRING)
    private Status status;

    @CreationTimestamp
    private Date trandate ;

    public String getAccount_number() {
        return accountNumber;
    }

    public void setAccount_number(String account_number) {
        this.accountNumber = account_number;
    }

    public String getInvestment_reason() {
        return investmentReason;
    }

    public void setInvestment_reason(String investment_reason) {
        this.investmentReason = investment_reason;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String full_name) {
        this.fullname = full_name;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getProduct_terms() {
        return product_terms;
    }

    public void setProduct_terms(String product_terms) {
        this.product_terms = product_terms;
    }

    public String getTop_up_frequency() {
        return top_up_frequency;
    }

    public void setTop_up_frequency(String top_up_frequency) {
        this.top_up_frequency = top_up_frequency;
    }

    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public String getMaturity_date() {
        return maturity_date;
    }

    public void setMaturity_date(String maturity_date) {
        this.maturity_date = maturity_date;
    }

    public String getInterest_rate() {
        return interest_rate;
    }

    public void setInterest_rate(String interest_rate) {
        this.interest_rate = interest_rate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCustomer_id() {
        return customerId;
    }

    public void setCustomer_id(String customer_id) {
        this.customerId = customer_id;
    }

    public String getSettlement_account() {
        return settlementAccount;
    }

    public void setSettlement_account(String settlement_account) {
        this.settlementAccount = settlement_account;
    }

    public String getProduct_code() {
        return product_code;
    }

    public void setProduct_code(String product_code) {
        this.product_code = product_code;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getInterest_due() {
        return interest_due;
    }

    public void setInterest_due(double interest_due) {
        this.interest_due = interest_due;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getPayment_mode() {
        return payment_mode;
    }

    public void setPayment_mode(String payment_mode) {
        this.payment_mode = payment_mode;
    }

    public String getMandate_option() {
        return mandate_option;
    }

    public void setMandate_option(String mandate_option) {
        this.mandate_option = mandate_option;
    }

    public String getClearing_bank() {
        return clearing_bank;
    }

    public void setClearing_bank(String clearing_bank) {
        this.clearing_bank = clearing_bank;
    }

    public String getCheque_no() {
        return cheque_no;
    }

    public void setCheque_no(String cheque_no) {
        this.cheque_no = cheque_no;
    }

    public boolean isLockinvestment() {
        return lockinvestment;
    }

    public void setLockinvestment(boolean lockinvestment) {
        this.lockinvestment = lockinvestment;
    }

    public boolean isIsechannel() {
        return isechannel;
    }

    public void setIsechannel(boolean isechannel) {
        this.isechannel = isechannel;
    }

    public boolean isAllowTopup() {
        return allowTopup;
    }

    public void setAllowTopup(boolean allowTopup) {
        this.allowTopup = allowTopup;
    }

    public double getPenalRate() {
        return penalRate;
    }

    public void setPenalRate(double penalRate) {
        this.penalRate = penalRate;
    }

    public double getMinDeposit() {
        return minDeposit;
    }

    public void setMinDeposit(double minDeposit) {
        this.minDeposit = minDeposit;
    }

    public double getTopUpAmount() {
        return topUpAmount;
    }

    public void setTopUpAmount(double topUpAmount) {
        this.topUpAmount = topUpAmount;
    }

    public Date getNextTopDate() {
        return nextTopDate;
    }

    public void setNextTopDate(Date nextTopDate) {
        this.nextTopDate = nextTopDate;
    }

    public String getRsm() {
        return rsm;
    }

    public void setRsm(String rsm) {
        this.rsm = rsm;
    }

    public double getInterest_margin() {
        return interest_margin;
    }

    public void setInterest_margin(double interest_margin) {
        this.interest_margin = interest_margin;
    }


    public enum Status {
        INIT, PROCESS, APPROVED, REJECTED, TERMINATED, DISBURSED;
    }
}
