package com.bank.excpetions;

public class InvalidAmount extends RuntimeException{
	public InvalidAmount(String m) {
		super(m);
	}
}
