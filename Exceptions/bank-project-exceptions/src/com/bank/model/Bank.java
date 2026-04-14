package com.bank.model;

public class Bank {
	
	public Bank(int account_id, String account_holder_name, int amount) {
		super();
		this.account_id = account_id;
		this.account_holder_name = account_holder_name;
		this.amount = amount;
	}
	private int account_id;
	private String account_holder_name;
	private int amount;
	private int balance;
	
	
	
	public int getAccount_id() {
		return account_id;
	}
	public void setAccount_id(int account_id) {
		this.account_id = account_id;
	}
	public String getAccount_holder_name() {
		return account_holder_name;
	}
	public void setAccount_holder_name(String account_holder_name) {
		this.account_holder_name = account_holder_name;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	
	
}
