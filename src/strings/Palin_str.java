package strings;

import java.util.Scanner;

public class Palin_str {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String name=sc.nextLine().trim();
		System.out.println("ur String is👉👉  "+name);
		
		String rev="";
		for(int i=0;i<name.length();i++) {
			rev=name.charAt(i)+rev;
		}
		System.out.println("reversed string is: "+rev);
		System.out.println("");
		
		if(name.equals(rev)) {
			System.out.println(name+" is palindrome.");
		}else {
			System.out.println(name+" is not a palindrome.");
		}
	}

}
