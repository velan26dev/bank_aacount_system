package bank_account;

import java.util.*;
import java.io.*;

public class Bank {

	static Map<String, Account> accounts = new HashMap<>();
	static Scanner sc = new Scanner(System.in);
	static final String FILE_NAME = "accounts.dat";

	public static void main(String[] args) {

		System.out.println("Welcome to the Bank\n");
		loadAccounts();
		int mainChoice;

		do {
			System.out.println("\n1. Create Account");
			System.out.println("2. Access Account");
			System.out.println("0. Exit");
			System.out.print("Enter your Choice: ");
			mainChoice = sc.nextInt();

			switch (mainChoice) {
			case 1:
				createAccount();
				saveAccounts();
				break;
			case 2:
				accessAccount();
				saveAccounts();
				break;
			case 0:
				saveAccounts();
				System.out.println("\nThank you for using Our Bank System!");
				break;
			default:
				System.out.println("Invalid Choice...!");
			}
		} while (mainChoice != 0);
	}

	static void createAccount() {

		System.out.println("\nChoose Account Type:");
		System.out.println("1. Savings Account");
		System.out.println("2. Current Account");

		int choice = sc.nextInt();

		System.out.print("Enter Account Number: ");
		String acNo = sc.next();
		
		if(accounts.containsKey(acNo)) {
			System.out.println("Account is already exists!");
			return;
		}
		
		System.out.print("Enter Account Holder Name: ");
		String name = sc.next();
		System.out.print("Enter Initial Balance: ");
		double inBal = sc.nextDouble();

		Account account;
		if (choice == 1) {
			account = new SavingsAccount(acNo, name, inBal);
		} else if (choice == 2) {
			account = new CurrentAccount(acNo, name, inBal);
		} else {
			System.out.println("Invalid Account Type!");
			return;
		}

		accounts.put(acNo, account);
		System.out.println("\nAccount Created Successfully!\n");
	}

	static void accessAccount() {
		
		System.out.print("Enter Account Number: ");
		String acNo = sc.next();
		
		Account account = accounts.get(acNo);
		if(account == null) {
			System.out.println("Account is not existed!");
			return;
		}
		
		int option;

		do {
			System.out.println("\nMenu");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Show Details");
			if (account instanceof SavingsAccount) {
				System.out.println("4. Apply Interest");
			}
			System.out.println("0. Go Back");
			System.out.print("\nEnter Your option: ");
			option = sc.nextInt();

			try {
				switch (option) {
				case 1: {
					System.out.print("Enter the deposit amount: ");
					double amount = sc.nextDouble();
					account.deposit(amount);
					break;
				}
				case 2: {
					System.out.print("Enter the withdraw amount: ");
					double amount = sc.nextDouble();
					account.withdraw(amount);
					break;
				}
				case 3: {
					account.details();
					break;
				}
				case 4: {
					if (account instanceof SavingsAccount) {
						((SavingsAccount) account).applyInterest();
					} else {
						System.out.println("Invalid option for this account type.");
					}
					break;
				}
				case 0: 
					break;
				default:
					System.out.println("Invalid Option...!");
				}
			} catch (InsufficientBalanceException e) {
				System.out.println(e);
			}
		} while (option != 0);
	}
	
	static void saveAccounts() {
		try {
			FileOutputStream fos = new FileOutputStream(FILE_NAME);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(accounts);
			System.out.println("Accounts Saved Successfully!");
		}
		catch(IOException e) {
			System.out.println("Error saving accounts...!");
		}
	}
	
	static void loadAccounts() {
		File file = new File(FILE_NAME);
		if(!file.exists()) {
			System.out.println("No saved accounts found...!");
			return;
		}
		try {
			FileInputStream fis = new FileInputStream(FILE_NAME);
			ObjectInputStream ois = new ObjectInputStream(fis);
			accounts = (HashMap<String, Account>)ois.readObject();
			System.out.println("Accounts loaded successfully!  Total Accounts: "+accounts.size());
		}
		catch(IOException | ClassNotFoundException e) {
			System.out.println("Error loading accounts...!");
		}
	}
}

