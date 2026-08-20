package Interface;

interface pay{
	void add();
}

class Addnumbers implements pay{
	int a=2;
	int b=5;
	public void add() {
		int sum=a+b;
		System.out.println(sum);
	}
}





public class Payments extends Addnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addnumbers p=new Addnumbers();
		p.add();
	}

}
