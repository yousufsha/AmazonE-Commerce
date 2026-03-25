package amazonTesting.org.JUnitTesting;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonSearch {
	
	public static WebDriver driver;
	
	
	
	@BeforeClass
	public static void launch() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.com/");
		System.out.println("Launch");
	}
	
	@AfterClass
	public static void close() {
//		driver.close();
		System.out.println("Close");
	}
	
	
	@BeforeTest
	public void startTime() {
		long str = System.currentTimeMillis();
		System.out.println("Start Time = "+ str);
	}
	
	@AfterTest
	public void endTime() {
		long end = System.currentTimeMillis();
		System.out.println("End Time = " + end);
		driver.quit();
	}
	
	
	@Test
	public void SearchIphone() {
		try {
			driver.findElement(By.xpath("//input[@data-action-type=\"DISMISS\"]")).click();
		}
		catch(Exception e) {
			System.out.println(e+" Dismiss button not available");
		}
		finally {
			driver.findElement(By.xpath("//input[@role=\"searchbox\"]")).sendKeys("Iphone");
			driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click();
	
			WebElement phone = driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 14')][1]"));
			Assert.assertTrue(phone.getText().contains("Apple iPhone"));
	}
	}
	
	@Test 
	public void findLanguale() {
		try {
			driver.findElement(By.xpath("//input[@data-action-type=\"DISMISS\"]")).click();
		}
		catch(Exception e) {
			System.out.println(e+" Dismiss button not available");
		}
		finally {
		List<WebElement> list = driver.findElements(By.xpath("//div[@id=\"icp-nav-flyout\"]"));
		
		boolean set = true;
		for(WebElement lang : list) {			
			if(lang.getText().contains("EN")) {
				set = true;
			}
			else {
				set = false;
			}
			break;
		}
		Assert.assertTrue(set);
		
	}
	}
	
	@Test
	public void addIphonetoList() {
		try {
			driver.findElement(By.xpath("//input[@data-action-type=\"DISMISS\"]")).click();
		}
		catch(Exception e) {
			System.out.println(e+" Dismiss button not available");
		}
		finally {
		driver.findElement(By.xpath("//input[@role=\"searchbox\"]")).sendKeys("Iphone"); // search iphone
		driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click(); // click search buttom
		driver.findElement(By.xpath("//span[contains(text(),'Apple iPhone 14')][1]")).click(); // select iphone model
		driver.findElement(By.xpath("//a[@aria-label='Add to List']")).click(); // Add to list
		
		String login = driver.findElement(By.xpath("//h1[contains(text(), 'Sign in or create account')]")).getText(); //Sign in page
		Assert.assertTrue(login.contains("Sign in"));
		}	
	}
	
	

}
