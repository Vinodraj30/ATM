package com.cg;

import java.util.ArrayList;
import java.util.List;

public class AtmOperationImp  implements AtmOperation{
	private User user;
	private List<String> transactions= new ArrayList<>(); 
	
	public AtmOperationImp(User user) {
		this.user = user;
	}

	@Override
	public void check_balance() {
		// TODO Auto-generated method stub
		System.out.println("Current Balance: " + user.getBalance());
		
	}

	@Override
	public void deposit(double amount) {
		// TODO Auto-generated method stub
		if (amount > 0) {
			user.setBalance(user.getBalance() + amount);
			transactions.add("Deposited amount: " + amount);
			System.out.println("Successfully deposited amount" + amount);
			
		} else {
			System.out.println("Invalid deposit amount.");
		}
		
		
	}

	@Override
	public void withdraw(double amount) throws insufficientFundException {
		// TODO Auto-generated method stub
		if (amount <= 0) {
			System.out.println("Invalid withdrawal amount.");
			return;
			
		}
		 
		if (amount > user.getBalance()) {
			throw new insufficientFundException("insufficient funds.");
			
		}
		user.setBalance(user.getBalance() - amount);
		transactions.add("Withdrawn: $" + amount);
		System.out.println("Succesfully withdraw $" + amount);
		
	}

	@Override
	public void mini_Statement() {
		System.out.println("--- Mini Statement ---");
		if (transactions.isEmpty()) {
			System.out.println("No transactions available.");
		} else {
			transactions.stream().skip(Math.max(0, transactions.size() - 5)).forEach(System.out::println);
		}
	}

}
