
	package com.klu.pfm.model;

	public abstract class Transaction {
	public String id;
	public String date;
	public double amount;
	String category;
	public Transaction() {}
	public Transaction(String id,String date,double amount,String category) {
		this.id=id;
		this.date=date;
		this.amount=amount;
		this.category=category;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public abstract String getType();
	}


