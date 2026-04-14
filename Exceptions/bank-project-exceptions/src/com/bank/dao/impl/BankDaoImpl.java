package com.bank.dao.impl;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.bank.dao.BankDao;
import com.bank.model.Bank;
import com.bank.excpetions.*;

public class BankDaoImpl implements BankDao {

	Bank addAccount[];
	Scanner sc = new Scanner(System.in);

	@Override
	public void createAccount() {
	try {
		System.out.println("enter how many accounts you want create");
		int size = sc.nextInt();
		addAccount = new Bank[size];
		for (int i = 0; i < addAccount.length; i++) {
			
			System.out.println("enter account number : ");
			int account_id = sc.nextInt();
			System.out.println("enter account holder name : ");
			String account_holder_name = sc.next();
			System.out.println("enter how much amount they want to deposit first");
			int amount = sc.nextInt();
			Bank b = new Bank(account_id, account_holder_name, amount);
			addAccount[i] = b;
			System.out.println("account created successfully");
		}
	}
	catch(InputMismatchException e) {
		System.out.println(e);
		sc.nextLine();
	}
	}
	

	@Override
	public Bank deposit_amount(int account_id, int depo_amount) {
		try {
		for (Bank b : addAccount) {
			boolean found=false;
			if (b.getAccount_id() == account_id) {
				found=true;
				if(depo_amount>0) {
				b.setAmount(b.getAmount() + depo_amount);
				System.out.println("total balance : " + b.getAmount());
			}
				}
			if(!found) {
				throw new AccountnotFoundException("account not found");
			}
		}
		}
		catch(InputMismatchException e) {
			System.out.println(e);
			sc.nextLine();
		}

		return null;

	}

	@Override
	public Bank withdraw_amount(int account_id, int withdraw_amount) {
		boolean found = false;
		for (Bank b : addAccount) 
		{
			if (b.getAccount_id() == account_id) {
				found = true;
				if (b.getAmount() >= withdraw_amount)
				{
					b.setAmount(b.getAmount() - withdraw_amount);
					System.out.println("total balance : " + b.getAmount());

				} else 
				{
					throw new AmountNotAvailable("required amount not available in your account");
				}
				return b;

			}
		}

		if (found == false) {
			throw new AccountnotFoundException("account not found");
		}
		return null;

	}

	@Override
	public Bank check_balance(int account_id) {
		boolean found=false;
		for (Bank b : addAccount)
		{
			
			if (b.getAccount_id() == account_id)
			{
				found=true;
				System.out.println(b.getAmount());
			}
			
		}
		if(!found) {
			throw new AccountnotFoundException("account not found");
		}
		
		
		return null;
	}

}
