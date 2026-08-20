package Programs;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		String res=(n%2==0)? "even":"odd";
		System.out.println(res);
		
	}

}




































//if((n&1)==0) {
//System.out.println("given number is even");
//}else {
//System.out.println("given number is odd number");
//}