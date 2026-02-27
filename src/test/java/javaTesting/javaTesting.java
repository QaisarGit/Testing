package javaTesting;

import org.testng.annotations.Test;

public class javaTesting {
	int z = 5; 
	int y = 30;

	@Test
	public void javaTesting() {

		System.out.println("class object");

		javaTesting myobj = new javaTesting(); 
 
		System.out.println("public class " + myobj.z);
		myMethod1();
	}

	static void myMethod1() { 

		System.out.println("my method in main class");
	}
}

///// another class
class asd extends javaTesting {
	final int x = 10;

	@Test
	public void clas() {

		asd obj = new asd();
		System.out.println("second class  =  " + obj.x);
		System.out.println(obj.y);
		System.out.println("without modified " + obj.x);
		// obj.x=50;
		System.out.println("modified " + obj.x);

		mymethod();
		
		
		  MyClass obj2= new MyClass();
	        obj2.display(); // Calls implemented method
	        obj2.show();    // Calls default method
	        MyInterface.print(); // Calls static method

	}

	static void mymethod() {
		System.out.println("this method in second class");

	}
}

////////////////////////////////
///=============================

interface MyInterface {
    // Abstract method
    void display();

    // Default method 
    default void show() {
        System.out.println("Default method in interface ===============");
    }

    // Static method
    static void print() {
        System.out.println("Static method in interface ===============");
    } 
}
class MyClass implements MyInterface {
    @Override
    public void display() {
        System.out.println("Implemented display method ===========");
    }
    
    @Test (description="Interface")
	public void inter() {
		
		
		System.out.println("interface testing ");
		Animal object= new cat();
		object.eat();
		object.walk();
		object.sleep();
		object.run();
		cat.talk();
		human obj1= new cat();
		obj1.work();
		obj1.learn();
		obj1.earn();
		cat.none();
		obj1.show();

	}
	
}
interface human{
	
	void learn();
	void work();
	void earn();
	default void show() {
        System.out.println("Default method in interface");
    }

}

interface Animal {
	
	void walk();
	void eat();
	void sleep();
	void run();
}

class cat implements Animal,human{
	
	@Override
	public void walk() {
		
		System.out.println(" cat can walk =======");
	}
	@Override
	public void run() {
		
		System.out.println(" cat can run =======");
	}
	@Override
	public void eat() {
		
		System.out.println("cat can eat veg and non veg");
		
	}
	@Override
	public void sleep() {
		
		System.out.println(" cat can sleep too");
	}
	
	static void talk() {
		
		System.out.println("animal and cat can talk to their counterfile");
	}
	@Override
	public void learn() {
		
		System.out.println("learning--===========");
	}
	@Override
	public void earn() { 
		System.out.println(" earning ===========");
	}
	@Override
	public void work() {
		System.out.println("human can work too ");
	}
	static void none() {
		System.out.println("nothing  special =========");
	}
	
}

///////////////

	class Animalss{
		void move() {
			System.out.println("Animal can move ");
		}
		void eat() {
			System.out.println(" animal can eat");
			
		};
		
	}

class goat extends Animalss{
	
	@Override
	void move() {
		System.out.println("goat can move");
	}
	void runss() { 
		System.out.println("goat can run too");
	}
}
 class ac{ 
	public static void main(String[] args) {
		goat g= new goat();
		g.move();
		g.eat();
		g.runss();

	}
	
	
}


