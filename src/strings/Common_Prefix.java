package strings;

import java.util.Scanner;

public class Common_Prefix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the string");
		int n=sc.nextInt();
		String[] str=new String[n];
		
		System.out.println("enter the elements: ");
		for(int i=0;i<=str.length;i++) {
			str[i]=sc.nextLine();
//			System.out.println(str[i]);
		}
		
		String prefix=str[0];
		for(int i=0;i<str.length;i++) {
			while(str[i].indexOf(prefix)!=0) {
				prefix=prefix.substring(0, prefix.length()-1);
			}
		}
		
		System.out.println(prefix);
	}

}
