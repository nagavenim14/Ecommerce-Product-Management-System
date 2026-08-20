package Arrays;
import java.util.Scanner;
public class Char_replace {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the character array: ");
		int size=sc.nextInt();
		char[] letters=new char[size];
		
		//take input from the user
		System.out.println("enter elements to the array: ");
		for(int i=0;i<letters.length;i++) {
			letters[i]=sc.next().charAt(0);
		}
		
		//display elements in the array
		System.out.println("elements in the character_array: ");
		for(int i=0;i<letters.length;i++) {
			System.out.println(letters[i]);
		}
		
		System.out.println("enter element to find: ");
		char find=sc.next().charAt(0);
		
		System.out.println("enter element to replace");
		char replace=sc.next().charAt(0);
		
		boolean isFound=false;
		
		for(int i=0;i<letters.length;i++) {
			if(letters[i]==find) {
				letters[i]=replace;
//				char temp=find;
//				find=replace;
//				replace=temp;
//				System.out.println(letters[i]);
				isFound=true;
				break;
			}
		}
		
		if(isFound==true) {
			System.out.println("letter found: "+find);
			System.out.println("after replacing the character_array");
			System.out.println(java.util.Arrays.toString(letters));
		}else {
			System.out.println("letter not found");
		}
	}

}
