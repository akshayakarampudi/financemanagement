 package com.klu.pfm.model;

public class Expense extends Income{
	private String paymentMode;
	public Expense() {
		super();
	}
	public Expense(String id, String date, double amount, String category, String source) {
        super(id, date, amount, category, source);
        this.paymentMode = paymentMode;
    }
	public String getType() {
		return "EXPENSE";
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	

	

}