package com.neptune.cba.Investment.Pojo;

public class SingleAcura {
    private String investmentId;
    private double accurrudeInterest;

    private double maturedInterest;

    private boolean allowTopUp;
    private double topUpAmount;

    private boolean canTerminate;

    private String settleAccount;

    private double principal;

    private boolean isUpfront;
    private boolean isMonthly;

    private boolean canPayInterest;

    private double accrudeYetUnpaid;



    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public double getAccurrudeInterest() {
        return accurrudeInterest;
    }

    public void setAccurrudeInterest(double accurrudeInterest) {
        this.accurrudeInterest = accurrudeInterest;
    }

    public boolean isAllowTopUp() {
        return allowTopUp;
    }

    public void setAllowTopUp(boolean allowTopUp) {
        this.allowTopUp = allowTopUp;
    }

    public double getTopUpAmount() {
        return topUpAmount;
    }

    public void setTopUpAmount(double topUpAmount) {
        this.topUpAmount = topUpAmount;
    }

    public boolean isCanTerminate() {
        return canTerminate;
    }

    public void setCanTerminate(boolean canTerminate) {
        this.canTerminate = canTerminate;
    }

    public String getSettleAccount() {
        return settleAccount;
    }

    public void setSettleAccount(String settleAccount) {
        this.settleAccount = settleAccount;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getMaturedInterest() {
        return maturedInterest;
    }

    public void setMaturedInterest(double maturedInterest) {
        this.maturedInterest = maturedInterest;
    }

    public boolean isUpfront() {
        return isUpfront;
    }

    public void setUpfront(boolean upfront) {
        isUpfront = upfront;
    }

    public boolean isMonthly() {
        return isMonthly;
    }

    public void setMonthly(boolean monthly) {
        isMonthly = monthly;
    }

    public boolean isCanPayInterest() {
        return canPayInterest;
    }

    public void setCanPayInterest(boolean canPayInterest) {
        this.canPayInterest = canPayInterest;
    }

    public double getAccrudeYetUnpaid() {
        return accrudeYetUnpaid;
    }

    public void setAccrudeYetUnpaid(double accrudeYetUnpaid) {
        this.accrudeYetUnpaid = accrudeYetUnpaid;
    }
}
