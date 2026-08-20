package Collections;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<Integer> p=new PriorityQueue<>();
		p.offer(5);
		p.offer(1);
		p.offer(2);
		p.offer(3);
		p.offer(4);
		
		System.out.println(p);
		
		Iterator i=p.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println("==================");
		while(!p.isEmpty()) {       //if queue is no empty
			System.out.println(p.poll());
			
		}
		//System.out.println(p.poll());
	}

}
