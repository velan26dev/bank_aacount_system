package bank_account;

public class SavingsAccount extends Account{
	private static final long serialVersionUID =1L;
	double interestRate = 0.03;
	
	public SavingsAccount(String acNo, String name, double inBal) {
		super(acNo, name, inBal);
	}
	
	public void applyInterest() {
		double interest = balance * interestRate;
		balance += interest;
		System.out.println("Interest Applied: ₹" + interest);
	}
}
