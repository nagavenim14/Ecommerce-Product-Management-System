package Collections;

import java.util.LinkedList;
import java.util.Queue;

public class Queueex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> s=new LinkedList<>();
		
		s.add("nagaveni");
		s.offer("veni");
		s.offer("chenna");
		s.offer("keshava");
		
//		int i=0;
//		while(i<s.size()) {
//			System.out.println(s.element());
//			i++;
//		}
		
		for(String i:s) {
			System.out.println(i);
		}
		
		System.out.println(s.remove("veni"));
		System.out.println(s);
	}

}
