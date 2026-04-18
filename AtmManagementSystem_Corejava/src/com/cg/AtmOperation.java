package com.cg;

public interface AtmOperation {
	
	public void check_balance();
	
	public void deposit(double amount);
	
	public void withdraw(double amount) throws insufficientFundException;
	public void mini_Statement();
	

}
