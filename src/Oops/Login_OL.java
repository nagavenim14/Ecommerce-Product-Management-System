package Oops;

import java.util.Scanner;

public class Login_OL {
	void Login(String username, String password) {
		System.out.println("Login successfully......🥰");
	}
	
	void Login(long mobilenumber, int OTP) {
		
		System.out.println("login successfully......🥰");
	}
	
	void Login(String email, int password1) {
		if(true) {
			System.out.println("login successfully.....🥰");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter your choice");
		System.out.println("1.Login using Username and Password.");
		System.out.println("2.Login using Mobile number and OTP.");
		System.out.println("3.Login using Email and Password.");
		int choice=sc.nextInt();
		switch(choice) {
		case 1: 
			System.out.println("enter username: ");
			String username=sc.next();
			
			System.out.println("enter password");
			String password=sc.next();
			Login_OL l=new Login_OL();
			l.Login(username, password);
			break;
			
		case 2:
			System.out.println("enter mobile number: ");
			System.out.println("mobile number should be 10 digits");
			long mobilenumber=sc.nextLong();
			System.out.println("enter OTP with 6 digits");
			int OTP=sc.nextInt();
			Login_OL l1=new Login_OL();
			l1.Login(mobilenumber, OTP);
			break;
			
		case 3:
			System.out.println("enter email: ");
			String email=sc.next();
			System.out.println("enter password in numbers");
			int password1=sc.nextInt();
			Login_OL l2=new Login_OL();
			l2.Login(email, password1);
			break;
			
			
		default:
		System.out.println("invalid choice");
		}
	}

}
