package com.bank.excpetions;

public class AmountNotAvailable extends RuntimeException{
	public AmountNotAvailable(String m) {
		super(m);
	}
}
