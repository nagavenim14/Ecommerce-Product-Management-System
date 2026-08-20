package strings;
import java.util.Scanner;
public class Addstr_pos {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a string: ");
		String s=sc.nextLine();
		System.out.println("ur string is👉  "+s);
		System.out.println(" ");
		
		//add at the begining
		System.out.println("enter word to add at the begining");
		String begin=sc.nextLine();
		String m=begin+" "+s.substring(0);
		System.out.println(m);
		System.out.println(" ");
		
		//add at the middle
		System.out.println("enter word to add at the middle");
		String middle=sc.nextLine();
		String n=m.substring(0,14)+ middle +" "+m.substring(14);
		System.out.println(n);
		System.out.println(" ");
		
		//add at the end
		System.out.println("enter word to add at the end");
		String end=sc.nextLine();
		String o=n.substring(0,24)+" "+end;
		System.out.println(o);
	}

}
