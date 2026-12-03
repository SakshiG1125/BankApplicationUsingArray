package com.exponent.bankapplication.validation;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Validate {
	static Scanner sc = new Scanner(System.in);

	public static long getAccountNumber() {
		long accountNum = (long) (Math.random() * Math.pow(10, 12));
		return accountNum;

	}

//	public static long getContactNumber() {
//		Account ac= new Account();
//		long contact=ac.getContact();
//		
//		if(contact>600000000 && contact<999999999) {
//			return contact;
//		}else {
//			System.out.println("Invalid Contact number!");
//			return getContactNumber();
//		}
//	
//	}
	
	public static String validateName() {
		System.out.println("Enter your Name: ");
		String name = sc.next();
		//single name:^[A-Za-z]{2,30}$
		//full name with spaces, hyphens, and apostrophes: ^[A-Za-z]+([ '-][A-Za-z]+)*$ 
		if(Pattern.matches("^[A-Za-z]{2,30}$", name)) {
			return name;
		}	else {
			System.out.println("Enter Correct name: ");
			return validateName();
		}
	}

	public static long validateContactNumber() {
//		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Contact Number: ");
		long contact = sc.nextLong();

		if (contact > 6000000000l && contact < 9999999999l) {
			return contact;
		} else {
			System.out.println("Invalid Contact number!");

		}
		return validateContactNumber();
	}

	public static String validatePanNumber() {
		while (true) {
			System.out.println("Enter the PAN number: ");
			String panNo = sc.next();

			String str = "[A-Z]{5}[0-9]{4}[A-Z]{1}";
			if ((panNo.matches(str))) {
				return panNo;
			}
			System.out.println("Invalid PanNo...Try again");

		}
	}

	public static String validateEmail() {
		System.out.println("Enter Email address: ");
		String email = sc.next();

		if (Pattern.matches("^[A-Za-z0-9.#_%-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", email)) {
			return email;
		} else {
			System.out.println("Invalid! Please check");
			return validateEmail();
		}

	}
	
	public static String validateAadhar() {
		System.out.println("Enter Aadhar Number: ");
		String aadharNo=sc.next();
		if(Pattern.matches("[2-9]{1}[0-9]{3}[0-9]{4}[0-9]{4}", aadharNo)) {
			return aadharNo;
		}else {
			System.out.println("Please enter valid Aadhar no.");
			return validateAadhar();
		}
	}

}
