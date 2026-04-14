package com.bank.client;

import java.util.InputMismatchException;
import java.util.Scanner;

import javax.security.auth.login.AccountNotFoundException;

import com.bank.dao.impl.BankDaoImpl;
import com.bank.excpetions.AccountnotFoundException;
import com.bank.excpetions.AmountNotAvailable;

public class BankClient {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankDaoImpl bankImpl=new BankDaoImpl();
		while(true) {
			System.out.println("select option");
			System.out.println("  1)create account    2)deposit     3)withdraw    4)checkbalance  5)exit");
			int choice=sc.nextInt();
			switch(choice){
			case 1:
				try {
				bankImpl.createAccount();
				}
				catch(InputMismatchException e) {
					System.out.println("invalid input enter correct data");
					sc.nextLine();
				}
				break;
			case 2:
				try {
				System.out.println("enter account id");
				int account_id=sc.nextInt();
				System.out.println("enter amount for deposit");
				int amount=sc.nextInt();
				bankImpl.deposit_amount(account_id,amount);
				}
				catch(InputMismatchException e) {
					System.out.println(e);
					sc.nextLine();
				}
				break;
			case 3:
				System.out.println("enter account id");
				int account_id1=sc.nextInt();
				System.out.println("enter amount for withdraw");
				int withdraw_amount=sc.nextInt();
			try {
				bankImpl.withdraw_amount(account_id1, withdraw_amount);
			}
			catch(AmountNotAvailable | AccountnotFoundException e) {
				System.out.println(e);
			}
				
				break;
			case 4:
			  try {	
				System.out.println("enter account number");
				int account_number=sc.nextInt();
				
				bankImpl.check_balance(account_number);
				}
				catch(InputMismatchException | AccountnotFoundException e) {
					System.out.println(e);
					sc.nextLine();
				}
				break;
			case 5:
				System.exit(0);
			default:
				System.out.println("choose valid option");
			}
		}
	}

}
