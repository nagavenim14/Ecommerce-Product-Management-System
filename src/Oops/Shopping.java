package Oops;
import java.util.Scanner;
public class Shopping {
	//total price
	void calculatePrice(double price, int quantity) {
		double total_price=price*quantity;
		System.out.println("total_price: "+total_price);
		System.out.println(" ");
	}
	
	//price after percentage discount
	void calculatePrice(double price, int quantity, double discount) {
		double total_price=price*quantity;
		double final_price=total_price-(total_price*discount/100);
		System.out.println("price after "+discount+"% discount is: "+final_price);
		System.out.println(" ");
	}
	
	//price after discount and gst
	void calculatePrice(double price, int quantity, double discount, int GST) {
		double total_price=price*quantity;
		double discount_price=total_price-(total_price*discount/100);
		double final_price=discount_price+(discount_price*GST/100);
		System.out.println("price after "+discount+"% discount and "+GST+ " %GST is: "+final_price);
		System.out.println(" ");
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shopping s=new Shopping();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter price: ");
		double price=sc.nextDouble();
		
		System.out.println("enter quantity: ");
		int quantity=sc.nextInt();
		
		s.calculatePrice(price, quantity);
		
		System.out.println("enter discount in %: ");
		double discount=sc.nextDouble();
		
		s.calculatePrice(price, quantity, discount);
		
		System.out.println("enter GST in %: ");
		int GST=sc.nextInt();
		
		s.calculatePrice(price, quantity, discount, GST);
		
	}

}
