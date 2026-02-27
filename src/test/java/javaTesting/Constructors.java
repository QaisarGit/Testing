package javaTesting;

import org.testng.annotations.Test;

import javaTesting.overloadingOverriding.calculator;

public class Constructors {

	Constructors() {
 
		System.out.println("default constructors");
	//	System.out.println("default constructors222222");

	}

	@Test
 	public void test() {

	//	Constructors s1 = new Constructors();
		
	//	parent p= new parent(); 
		child c =new child();
	}
}

class parent {
	
	parent(){
		System.out.println("parents class");
	}
	
}
class child extends parent { 
	
	child(){
		System.out.println("child class---");
	}
}

 class overloadingOverriding {

	class calculator{
		
		int add(int a, int b) {
			return a+b;
		}
		
		int add(int a, int b, int c) {
			return a+b+c;
			
		}
		double add(double a , double b) {
			return a-b;
			
		}
		 
	}
	
	@Test (description="over loading")
	public void calculation() {
		calculator calc= new calculator(); 
		System.out.println(calc.add(4, 90));
		System.out.println(calc.add(3,30,98));
		System.out.println(calc.add(13.09, 9.99)); 
	}
	
	@Test(description="overridding")
	public void overriding() {
		
		
	}
}
