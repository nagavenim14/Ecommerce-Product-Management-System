//polymorphism

package Oops;
public class Sport{	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sports s=new Sports();
		Sports foot=new Football();
		Sports Basket=new Basketball();
		Sports rugby=new Rugby();
		s.play();
		foot.play();
		Basket.play();
		rugby.play();
	}

}
class Sports{
	void play() {
		System.out.println("play method");
	}
}
class Football extends Sports{
	void play() {
		System.out.println("playing football");
	}
}

class Basketball extends Sports{
	void play() {
		System.out.println("playing basketball");
	}
}

class Rugby extends Sports{
	void play() {
		System.out.println("playing rugby");
	}
}
