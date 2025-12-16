 package com.klu.pfm.model;


public class Income extends Transaction {

    private String source;   // Salary / Gift / Interest / etc.

    public Income() {
        super();
    }

    public Income(String id, String date, double amount, String category, String source) {
        super(id, date, amount, category);
        this.source = source;
    }

    // Getter & Setter
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
    public String getType() {
    	return "INCOME";
    }
}