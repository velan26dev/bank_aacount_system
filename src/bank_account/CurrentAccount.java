package bank_account;

public class CurrentAccount extends Account{
	private static final long serialVersionUID =1L;
	double overdraftedLimit = 1000;
	
	public CurrentAccount(String acNo, String name, double inBal) {
		super(acNo, name, inBal);
	}
	
	@Override
	public void withdraw(double amount) throws InsufficientBalanceException{
		if(amount <= (balance+overdraftedLimit)) {
			balance -= amount;
			System.out.println("Withdrawn ₹" + amount + ". New Balance: ₹" + balance);
		}
		else {
			throw new InsufficientBalanceException("Overdraft Limit Exceeded!");
		}
	}
}
