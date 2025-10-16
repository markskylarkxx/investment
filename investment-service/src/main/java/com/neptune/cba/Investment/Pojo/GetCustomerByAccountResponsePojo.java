package com.neptune.cba.Investment.Pojo;

import customers.Customers;

public class GetCustomerByAccountResponsePojo {

    private Customers.GetCustomerByAccountResponse getCustomerResponse;
    private String Code;
    private  Customers.GetCorporateByAccountResponse getCorporateByAccountResponse;

    private boolean status;

    public Customers.GetCustomerByAccountResponse getGetCustomerResponse() {
        return getCustomerResponse;
    }

    public void setGetCustomerResponse(Customers.GetCustomerByAccountResponse getCustomerResponse) {
        this.getCustomerResponse = getCustomerResponse;
    }

    public String getCode() {
        return Code;
    }

    public void setCode(String code) {
        Code = code;
    }

    public Customers.GetCorporateByAccountResponse getGetCorporateByAccountResponse() {
        return getCorporateByAccountResponse;
    }

    public void setGetCorporateByAccountResponse(Customers.GetCorporateByAccountResponse getCorporateByAccountResponse) {
        this.getCorporateByAccountResponse = getCorporateByAccountResponse;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
