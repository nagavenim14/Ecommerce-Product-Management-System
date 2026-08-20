package Oops;
import java.util.Scanner;
class Shaape{
	void getPerimeter() {
		System.out.println("perimeter of a circle");
	}
	
	void getArea() {
		System.out.println("area of a circle: ");
	}
}
class Cirrcle extends Shaape{
	double radius;
	double pi=3.14;
	@Override
	void getPerimeter() {
		double perimeter=2*pi*radius;
		System.out.println("perimeter of a circle: " +perimeter );
	}
	
	@Override
	void getArea() {
		double area=pi*radius*radius;
		System.out.println("area of a circle: "+area);
	}
}
public class Area_inheritence {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Cirrcle c=new Cirrcle();
		System.out.println("enter radius: ");
		c.radius=sc.nextDouble();
		
		c.getPerimeter();
		c.getArea();
	}
}