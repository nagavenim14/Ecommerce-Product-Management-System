package strings;

import java.util.Arrays;
import java.util.Scanner;

public class Anonyms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter string one: ");
		String s1=sc.nextLine();
		
		System.out.println("enter string two: ");
		String s2=sc.nextLine();
		
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		
		if(s1.length() != s2.length()) {
			System.out.println("Not Anagrams");
			return;
		}
		
		char[] array1=s1.toCharArray();
		char[] array2=s2.toCharArray();
		
		Arrays.sort(array1);
		Arrays.sort(array2);
		
		if(Arrays.equals(array1, array2)) {
			System.out.println("Anagrams");
		}else {
			System.out.println("Not Anagrams");
		}
		
	}

}
