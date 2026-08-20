package strings;

import java.util.Scanner;

public class Reverse_str {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String name=sc.nextLine();
		System.out.println("ur String is👉👉  "+name);
		
		String rev=" ";
		for(int i=0;i<name.length();i++) {
			rev=name.charAt(i)+rev;
		}
		System.out.println(" ");
		System.out.println("the reverse of ur string is: ");
		System.out.println(rev);
	}

}
