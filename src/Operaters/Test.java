package Operaters;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=1, b=2, c=3;
		int largest;
		largest = (a > b) ? ((a > c) ? a : c)
                : ((b > c) ? b : c);
		
		System.out.println(largest);
	}

}
