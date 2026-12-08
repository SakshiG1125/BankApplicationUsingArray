package com.exponent.bankapplication.serviceimpl;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

import com.exponent.bankapplication.model.Account;
import com.exponent.bankapplication.model.Constant;
import com.exponent.bankapplication.service.RBI;
import com.exponent.bankapplication.validation.Validate;

public class SBIImpl implements RBI {
	Scanner sc = new Scanner(System.in);
	// Array define
	Account[] accounts = new Account[Constant.maxLength];
	boolean isCreated = false;
	static FileOutputStream file=null;//just define or initialize as null

	public static void createFile() {
		try {
		file = new FileOutputStream("AccountDetails.txt");
		}catch(Exception e){
			
		}
	}
	
	
	
	@Override
	public void createAccount() {
		System.out.println("Enter the number of accounts you want to add: ");
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {
			Account ac = new Account();

			String name = Validate.validateName();
			ac.setAccountHolderName(name);

			String aadharNo = Validate.validateAadhar();
			ac.setAdharcardNumber(aadharNo);

			String panNumber = Validate.validatePanNumber();
			ac.setPancardNumber(panNumber);

			long contactNumber = Validate.validateContactNumber();
			ac.setContact(contactNumber);

			String email = Validate.validateEmail();
			ac.setEmail(email);

			System.out.println("Enter account opening amount: ");
			ac.setAccountBalance(sc.nextDouble());

			long accountNumber = Validate.getAccountNumber();
			System.out.println("Your Account number is: " + accountNumber);
			ac.setAccountNumber(accountNumber);

			accounts[i] = ac;
			try {
//				FileOutputStream file = new FileOutputStream("AccountDetails.txt");
				ObjectOutputStream obj = new ObjectOutputStream(file);
				obj.writeObject(ac);
				System.out.println("Serialization process completed successfully...");

			} catch (Exception e) {
				System.out.println("Exception occured in Serialization process");
				e.printStackTrace();
				
			}

			isCreated = true;

		}
	}

	@Override
	public void showAccountDetails() {
		if (isCreated) {
			System.out.println("Enter your Account number: ");
			long accNo = sc.nextLong();
			boolean isFound = false;
			for (Account ac : accounts) {
				if (ac != null && accNo == ac.getAccountNumber()) {
					System.out.println(ac);
					isFound = true;
				}
			}
			if (!isFound) {
				System.out.println("Enter valid account number!");
			}
		} else {
			System.out.println("You need to first create the account.");
			createAccount();
		}

	}

	@Override
	public void showAllAccountDetails() {
		if (isCreated) {
			for (Account ac : accounts) {
				if (ac != null) {
					System.out.println(ac);
				}

			}
		}
	}

	@Override
	public void showAccountBalance() {
		if (isCreated) {
			System.out.println("Enter your Account number: ");
			long accNo = sc.nextLong();
			boolean isFound = false;
			for (Account ac : accounts) {
				if (ac != null && accNo == ac.getAccountBalance()) {
					System.out.println(ac);
					isFound = true;
				}
			}
			if (!isFound) {
				System.out.println("Enter valid account number!");
			}
		} else {
			System.out.println("You need to first create the account.");
			createAccount();
		}

	}

	@Override
	public void withdrawMoney() {
		if (isCreated) {
			System.out.println("Enter your account number: ");
			long accNo = sc.nextLong();

			for (Account ac : accounts) {
				if (ac != null && accNo == ac.getAccountNumber()) {
					System.out.println("Enter the amount you want to withdraw: ");
					double withDraw = sc.nextDouble();

					if (withDraw <= 0 || withDraw % 100 != 0) {
						System.out.println("Invalid amount.");
						return;
					}
					if (withDraw > ac.getAccountBalance()) {
						System.out.println("Insufficient balance");
						return;
					}

					double updateBalance = ac.getAccountBalance() - withDraw;
					ac.setAccountBalance(updateBalance);
					System.out.println("Successfull withdrawal of Rs. " + withDraw);
					System.out.println("Your current updated balance is : Rs." + updateBalance);
				}
			}
		} else {
			System.out.println("You need to first create the account.");
			createAccount();
		}

	}

	@Override
	public void depositeMoney() {
		if (isCreated) {
			System.out.println("Enter your account number: ");
			long accontNo = sc.nextLong();

			for (Account ac : accounts) {
				if (ac != null && accontNo == ac.getAccountNumber()) {
					System.out.println("Enter the amount you want to deposit: ");
					double deposit = sc.nextDouble();

					if (deposit <= 0) {
						System.out.println("Deposite amount must be greater than 0");
						return;
					}
					double updatedBalance = ac.getAccountBalance() + deposit;
					ac.setAccountBalance(updatedBalance);

					System.out.println("Amount Deposited Successfully");
					System.out.println("Your current updated balance is: " + updatedBalance);
					return;
				}
			}
			System.out.println("Enter correct account number!");
		} else {
			System.out.println("You need to first create the account.");
			createAccount();
		}
	}

	@Override
	public void updateAccountDetails() {
		if (isCreated) {
			System.out.println("Enter your account number: ");
			long accontNo = sc.nextLong();

			for (Account ac : accounts) {
				if (accontNo == ac.getAccountNumber()) {

					while (true) {
						System.out.println("___________________________");
						System.out.println("|  Update Account detail:  |");
						System.out.println("----------------------------");
						System.out.println("|1.| Update Contact number |");
						System.out.println("|2.| Update Email Address  |");
						System.out.println("|3.| Update both           |");
						System.out.println("|4.| Exit                  |");
						System.out.println("|__|_______________________|");
						System.out.println("\nEnter your choice:        ");

						int ch = sc.nextInt();

						if (ch == 4) {
							System.out.println("Exiting update menu...");
							return;
						}

						if (ch < 1 || ch > 3) {
							System.out.println("Invalid Choice");
							continue;
						}

						if (ch == 1 || ch == 3) {
							System.out.println("Enter new Contact number: ");
							long newContact = sc.nextLong();
							ac.setContact(newContact);
							System.out.println("Contact succesfully updated");

						}

						if (ch == 2 || ch == 3) {
							System.out.println("Enter new Email Address: ");
							String newEmail = sc.next();
							ac.setEmail(newEmail);
							System.out.println("Email succesfully updated");
						}

					}
				}
				System.out.println("Account number not found");
			}
		} else {
			System.out.println("You need to first create the account.");
			createAccount();
		}

	}

}
