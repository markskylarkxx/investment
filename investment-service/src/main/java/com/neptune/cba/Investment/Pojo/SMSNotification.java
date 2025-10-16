package com.neptune.cba.Investment.Pojo;

public class SMSNotification {

    private  String title;
    private  String message;
    private  String message_priority;
    private String reciever_phone_number;
    private String reciever_phone_country;

    private double amount;
    private double balance;

    private String dec;
    private String acc_no;

    private String transdate;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage_priority() {
        return message_priority;
    }

    public void setMessage_priority(String message_priority) {
        this.message_priority = message_priority;
    }

    public String getReciever_phone_number() {
        return reciever_phone_number;
    }

    public void setReciever_phone_number(String reciever_phone_number) {
        this.reciever_phone_number = reciever_phone_number;
    }

    public String getReciever_phone_country() {
        return reciever_phone_country;
    }

    public void setReciever_phone_country(String reciever_phone_country) {
        this.reciever_phone_country = reciever_phone_country;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getDec() {
        return dec;
    }

    public void setDec(String dec) {
        this.dec = dec;
    }

    public String getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(String acc_no) {
        this.acc_no = acc_no;
    }

    public String getTransdate() {
        return transdate;
    }

    public void setTransdate(String transdate) {
        this.transdate = transdate;
    }
}
