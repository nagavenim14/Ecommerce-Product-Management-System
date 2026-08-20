package Oops;

import java.util.Scanner;
class Person {
	String firstname;
	String lastname;
	void getfirstname() {
		System.out.println("first name: "+firstname);
	}
	
	void getlastname() {
		System.out.println("lastname: "+lastname);
	}
}

class Employee extends Person{
	int emp_id;
	String jobtitle;
	void get_emp_id() {
		super.getfirstname();
		this.getlastname();
		System.out.println("employee id: "+emp_id);
	}
	@Override
    void getlastname() {
        System.out.println("Last Name: " + lastname);
        System.out.println("jobtitle: " + jobtitle);
    }
}

public class Company {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Employee emp=new Employee();
		
		System.out.println("enter employee details: ");
		
		System.out.println("enter first name: ");
		String firstname=sc.nextLine();
		
		System.out.println("enter last name: ");
		String lastname=sc.nextLine();
		
		System.out.println("enter jobtitle: ");
		String jobtitle=sc.nextLine();
		
		System.out.println("enter employee_id: ");
		int emp_id=sc.nextInt();
		
		emp.firstname=firstname;
		emp.lastname=lastname;
		emp.emp_id=emp_id;
		emp.jobtitle=jobtitle;
		System.out.println("employee details are: ");
		System.out.println(" ");
		emp.get_emp_id();
	}
}
