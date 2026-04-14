package com.bank.dao;

import javax.security.auth.login.AccountNotFoundException;

import com.bank.model.Bank;

public interface BankDao {

	public void createAccount();
	public  Bank deposit_amount(int account_id,int depo_amount);
	public Bank withdraw_amount(int account_id,int withdraw_amount) throws AccountNotFoundException;
	public Bank check_balance(int account_id);
}
