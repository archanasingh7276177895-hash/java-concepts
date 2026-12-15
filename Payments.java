package com.model;

public class Payments {
    private String cardNo;
    private double amt;

    public Payments() {}

    public Payments(String cardNo, double amt) {
        this.cardNo = cardNo;
        this.amt = amt;
    }

    public String getCardNo() { 
    	return cardNo; 
    	}
    public void setCardNo(String cardNo) { 
    	this.cardNo = cardNo; 
    	}

    public double getAmt() { 
    	return amt;
    	}
    public void setAmt(double amt) { 
    	this.amt = amt; 
    	}
}