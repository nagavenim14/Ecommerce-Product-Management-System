package Methods;

public class Prg1 {
	public static void main(String[] args) {
		double sal= calculate(130007.36,5035.6,1000.0);
		System.out.println(sal);
		
//		Prg1 s=new Prg1();
//		double sal=s.calculate(130062.4, 5035.7, 1000.0);
//		System.out.println(sal);
	}
	public static double calculate(double basic, double hra, double tax) {
		double totalsal= basic+hra+tax;
		return totalsal;
	}
	
	
}

