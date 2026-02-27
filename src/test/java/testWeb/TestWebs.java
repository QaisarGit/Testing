package testWeb;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestWebs { 
	public static WebDriver driver;

	@BeforeTest
	public void mytest() throws InterruptedException {
		System.out.println("my web serve");
		//WebDriverManager.chromedriver().setup();
	//	WebDriverManager.firefoxdriver().setup();
		//Thread.sleep(4000);
	//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

		


		// WebDriver driver= new ChromeDriver();
		driver= new FirefoxDriver();  
		//driver = new ChromeDriver();

		driver.manage().window().maximize();
		// driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// driver.get("https://www.google.com/");
		// driver.get("https://humanityfirsttrust.website2.me/");
		//Thread.sleep(1000); 

		// driver.quit();
	}

	@Test
	public void mywebserve() throws InterruptedException {
		System.out.println("tesh test");
		// driver.get("https://humanityfirsttrust.website2.me/");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement submit = driver.findElement(By.id("submit"));
		username.sendKeys("student"); 
		password.sendKeys("Password123"); 
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Max 10 seconds

		submit.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div/div/section/div/div/article/div[2]/div/div/div/a")).click();
		Thread.sleep(2000);
		driver.get("https://practicetestautomation.com/practice-test-login/");
	} 
	

	@AfterTest
	public void QuitScreen() throws InterruptedException {
		Thread.sleep(1000);
		driver.quit();
	}
}
