package bank_account;

import java.io.Serializable;

public class Account implements Serializable{
	private static final long serialVersionUID =1L;
	
	protected String accountNumber;
	protected String accountHolderName;
	protected double balance;
	
	Account(String acNo, String name, double inBal){
		accountNumber = acNo;
		accountHolderName = name;
		balance = inBal;
	}
	
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited ₹" + amount + ". New Balance: ₹" + balance);
	}
	
	public void withdraw(double amount) throws InsufficientBalanceException{
		if(amount <= balance) {
			balance -= amount;
			System.out.println("Withdrawn ₹" + amount + ". New Balance: ₹" + balance);
		}
		else {
			throw new InsufficientBalanceException("Insufficient Balance! Available: ₹" + balance);
		}
	}
	
	public void details() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Holder Name: " + accountHolderName);
		System.out.println("Available Balance: " + balance);
	}
}
