package Arrays;
import java.util.Scanner;
public class Char_arr {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of the Character_array: ");
		int size=sc.nextInt();
		char[] letter=new char[size];
		
		//input from the user
		System.out.println("enter letters into character array:");
		for(int i=0;i<letter.length;i++) {
			letter[i]=sc.next().charAt(0);
		}
		
		//display characters in an array
		System.out.println("elements in an character_array is: ");
		for(int i=0;i<letter.length;i++) {
			System.out.println(letter[i]);
		}
		
		int vowel_count=0;
		int cons_count=0;
		
		for(int i=0;i<letter.length;i++) {
			if(letter[i]=='a' || letter[i]=='e' || letter[i]=='i' || letter[i]=='o' || letter[i]=='u' ||
			   letter[i]=='A' || letter[i]=='E' || letter[i]=='I' || letter[i]=='O' || letter[i]=='U') {
				vowel_count++;
			}else {
				cons_count++;
			}
		}
		System.out.println("vowels in given elements are: "+vowel_count);
		System.out.println("consonants in given elements are: "+cons_count);
	}
}
