package com.bank.excpetions;

public class AccountnotFoundException extends RuntimeException {
	public AccountnotFoundException(String m){
		super(m);
	}
}

