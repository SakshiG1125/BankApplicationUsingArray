package com.exponent.bankapplication.model;

public class Constant {
	public static final int maxLength = 10;
}
	
//	@Override
//	public void updateAccountDetails() {
//	    if (isCreated) {
//	        System.out.println("Enter your account number: ");
//	        long accontNo = sc.nextLong();
//
//	        for (Account ac : accounts) {
//	            if (ac != null && accontNo == ac.getAccountNumber()) {
//	                System.out.println("___________________________");
//	                System.out.println("|  Update Account detail:  |");
//	                System.out.println("----------------------------");
//	                System.out.println("|1.| Update Contact number |");
//	                System.out.println("|2.| Update Email Address  |");
//	                System.out.println("|3.| Update both           |");
//	                System.out.println("|__|_______________________|");
//	                System.out.println("\nEnter your choice:        ");
//
//	                int ch = sc.nextInt();
//
//	                if (ch < 1 || ch > 3) {
//	                    System.out.println("Invalid Choice");
//	                    return;
//	                }
//
//	                if (ch == 1 || ch == 3) {
//	                    System.out.println("Enter new Contact number: ");
//	                    long newContact = sc.nextLong();
//	                    ac.setContact(newContact);
//	                    System.out.println("Contact successfully updated");
//	                }
//
//	                if (ch == 2 || ch == 3) {
//	                    System.out.println("Enter new Email Address: ");
//	                    String newEmail = sc.next();
//	                    ac.setEmail(newEmail);
//	                    System.out.println("Email successfully updated");
//	                }
//	                return;
//	            }
//	        }
//	        System.out.println("Enter correct account number!");
//	    } else {
//	        System.out.println("You need to first create the account.");
//	        createAccount();
//	    }
//	}



