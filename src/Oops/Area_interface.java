package Oops;

interface Shape{
	void getArea();
}

class Rectangle implements Shape{
	double length;
	double breath;
	Rectangle(double length, double breath) {
		this.length=length;
		this.breath=breath;
	}
	public void getArea() {
		double area=length*breath;
		System.out.println("area of a rectangle: "+area);
	}
}

class Circle implements Shape{
	double pi=3.14;
	double r;
	Circle(double r) {
		//this.pi=pi;
		this.r=r;
	}
	
	public void getArea() {
		double area_c=pi*r*r;
		System.out.println("area of a circle is: "+area_c);
	}
}

class Triangle implements Shape{
	double h=0.5;
	double base;
	double height;
	
	Triangle(double base, double height){
		this.base=base;
		this.height=height;
	}
	
	public void getArea() {
		double area_t=h*base*height;
		System.out.println("area of a triangle: "+area_t);
	}
}

public class Area_interface{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r=new Rectangle(45.2, 33.2);
		r.getArea();
		
		Circle c=new Circle(5);
		c.getArea();
		
		Triangle t=new Triangle(6, 5.4);
		t.getArea();
	}
}