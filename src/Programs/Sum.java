package Programs;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int number=sc.nextInt();
		
		while(number>=10) {
			int sum=0;
			while(number>0) {
				sum+=number%10;
				number=number/10;
			}
			number=sum;
			System.out.println("sum: "+sum);
		}
		System.out.println("single digit sum: "+number);
		sc.close();
	}

}
