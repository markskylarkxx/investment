package com.neptune.cba.Investment.Pojo;

public class EMAILNotification {

    private  String title;
    private  String message;
    private  String message_priority;
    private  String reciever_email;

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

    public String getReciever_email() {
        return reciever_email;
    }

    public void setReciever_email(String reciever_email) {
        this.reciever_email = reciever_email;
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
