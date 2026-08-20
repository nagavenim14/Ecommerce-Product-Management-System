package Oops;

interface Animal{
	void bark();
}
class Dog implements Animal{
	@Override
	public void bark() {
		System.out.println("Dog is barking");
	}
}

public class Animal_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d=new Dog();
		d.bark();
	}

}
