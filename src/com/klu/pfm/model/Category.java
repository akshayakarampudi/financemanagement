 package com.klu.pfm.model;

public class Category {
	private String name;
	private double budgetLimit;
	public Category(){}
	public Category(String name,double budgetLimit) {
		this.name=name;
		this.budgetLimit=budgetLimit;
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getBudgetLimit() {
		return budgetLimit;
	}
	public void setBudgetLimit(double budgetLimit) {
		this.budgetLimit = budgetLimit;
	}

}