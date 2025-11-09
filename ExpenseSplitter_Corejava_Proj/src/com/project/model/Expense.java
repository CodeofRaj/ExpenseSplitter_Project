package com.project.model;

public class Expense {
	private User paidby;
	private double amount;
	
	
	
	
	
	
	
	
	
	public User getPaidby() {
		return paidby;
	}
	public void setPaidby(User paidby) {
		this.paidby = paidby;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	
	////////
	public Expense(User paidby, double amount) {
		super();
		this.paidby = paidby;
		this.amount = amount;
	}
	

}
