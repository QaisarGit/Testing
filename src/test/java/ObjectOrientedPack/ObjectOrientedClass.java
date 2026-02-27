package ObjectOrientedPack;

import java.util.List;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class ObjectOrientedClass {

	int x, y, z;
	int year;

	// encapsulation
	private String name;
	private String ID;
	private int age;
	private String add;

	public String getAdd() { 
		return add;
	}

	public void setAdd(String add) { 
		this.add = add;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return ID;
	}

	public int getAge() { 
		return age;
	}

	public void setId(String ID) { 
		this.ID = ID;
	}

	public void setAge(int age) { 
		this.age = age;
	}

	public static void main(String[] args) {
		ObjectOrientedClass p = new ObjectOrientedClass();
		ObjectOrientedClass p1 = new ObjectOrientedClass();
		ObjectOrientedClass p2 = new ObjectOrientedClass();

		p.setName("Geek");
		p.setAge(22);
		p.setId("2222");
		p.setAdd("okhla new delhi ");
		System.out.println("Name=> " + p.getName());
		System.out.println("Name=> " + p.getId());
		System.out.println("Name=> " + p.getAge());
		System.out.println("Address is " + p.getAdd());
	}

	// @Test
	public void Class() {
		System.out.println("Before Suite\n" + "Before Test\n" + "Before Class\n" + "Before Method\n\n" + "Test\n\n"
				+ "After Method\n" + "After Class\n" + "After Test\n" + "After suirte\n");
		WebDriver driver = null;
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/gp/css/order-history?ref_=nav_orders_first");

		List<WebElement> elements = driver.findElements(By.id("twotabsearchtextbox"));

		int count = elements.size();
		System.out.println("Total elements found: " + count);

	}

	@Test(description = "OOPT, classes, object, constructors,method , "
			+ "function,instances,inheritance,encapsulation,"
			+ " polymorphism,asbtraction,interface,Function , Methods")
	public void OOPTs() {

		// MathPro();
		MyMethod("name 1", 23, 33.33, 230000);
		MyMethod("name1", 25, 22.50, 120000);
		MyMethod("name2", 215, 222.05, 1203000);
		System.out.println("sum of two no's is " + sum(5, 7));
		System.out.println("sum of three no's is " + sum(5.05, 7.05, 07.70));
		System.out.println("sum of four no's is " + sum(5.000, 7.555, 5.55, 777.3333));
		System.out.println(sum("name11", "asddaskkkjsda"));
		// creation of object
		ObjectOrientedClass obj = new ObjectOrientedClass();
		System.out.println("sum of public method  " + obj.suma(444, 555));
		System.out.println("valuue of z is " + obj.z);
		ObjectOrientedClass car1 = new ObjectOrientedClass("calro");
		ObjectOrientedClass car2 = new ObjectOrientedClass(2000, "yashika");
		car1.Print();
		car2.Print();

	}

	static void MathPro() {

		System.out.println(Math.max(5, 10));
		System.out.println(Math.min(5, 10));
		System.out.println(Math.sqrt(64));
		System.out.println(" absolute value === " + Math.abs(-4.7));
		System.out.println("  === " + Math.pow(2, 3));
		int randomNum = (int) (Math.random() * 1000);
		System.out.println(" random no  === " + randomNum);
		Random r = new Random();
		char c = (char) (r.nextInt(26) + 'A');
		System.out.println("random char is " + c);
		System.out.println(" rounds to the nearest intege === " + Math.round(4.6));
		System.out.println("returns the smallest integer greater than or equal to x)d === " + Math.ceil(4.1));
		System.out.println(" rounds down returns the largest integer less than or equal to " + Math.floor(4.9));

		// System.out.println(" power of first is second === "+Math.pow(2, 3));
		// System.out.println(" power of first is second === "+Math.pow(2, 3));
	}

	static void MyMethod(String name, int age, double temp, double salary) {
		System.out.println(
				"My name is " + name + " my age is " + age + " today temp is " + temp + "my salary is " + salary);

	}

	static int sum(int x, int y) {
		return x + y;
	}

	static double sum(double d, double e, double f) {
		// float a=(d+e+f);
		return d + e + f;
	}

	static double sum(double x, double y, double z, double a) {
		return x + y + z + a;

	}

	static String sum(String name, String add) {
		return name + add;

	}

	public int suma(int a, int b) {
		return a + b;

	}

	// constructors
	public ObjectOrientedClass() {
		x = 5;
		y = 9;
		z = x + y;
	}

	public ObjectOrientedClass(String name) {
		this(2020, name);

	}

	public ObjectOrientedClass(int year, String name) {

		this.name = name;
		this.year = year;
	}

	public void Print() {
		System.out.println("year is " + year + "modal name is " + name);
	}

}



/*
interface Animal {
	public void move();
	public void run();
	public void eat();
	public void sleep();
}

interface Sea {
	public void fish();
	public void snakes();
	public void ships();

}

class cat implements Animal, Sea {
	public void move() {
		System.out.println("cat can move");
	}

	public void run() {
		System.out.println("cat can rum ");
	}

	public void eat() {
		System.out.println("cat can eat ");
	}

	public void sleep() {
		System.out.println("cat can sleep ");
	}

	public void fish() {
		System.out.println("fish  can sweam ");
	}

	public void snakes() {
		System.out.println("snake can run ");
	}

	public void ships() {
		System.out.println("ships  can navigate ");
	}

	public static void main(String[] args) {
		Animal a = new cat();
		Sea s = new cat();
		a.move();
		a.run();
		a.eat();
		a.sleep();

		s.ships();
		s.fish();
		s.snakes();

	}

}

abstract class ship {
	abstract void navy();

	void fuel() {
		System.out.println("ship engine requires it ");
	}
} 

class sea extends ship {

	@Override
	void navy() {
		System.out.println(" ship navigates");
	}
}

*/


