package com.sk.spring.finalexam.model;

public class Payment {

    private String method;
    private double amount;

    public Payment() {}
    
	public Payment(String method, double amount) {
		super();
		this.method = method;
		this.amount = amount;
	}


	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

    
}