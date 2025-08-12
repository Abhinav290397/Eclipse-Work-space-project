package switchTo_different_Window;

import static org.junit.Assert.*;

import java.time.Duration;
import java.util.Set;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class switchWindow {
	WebDriver driver;
	String baseURL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.letskodeit.com/practice";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.manage().window().maximize();

	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();

	}

	@Test
	public void test() throws Exception {
		driver.get(baseURL);
		
		// Handle the multiple windows		
		
		
//			String parentHandle=driver.getWindowHandle();
//	System.out.println("parent Handle is :" + parentHandle);
//	
//	WebElement clcikButton=driver.findElement(By.id("openwindow"));
//	clcikButton.click();
//	
//	Set<String> handles= driver.getWindowHandles();
//	for(String XYZ:handles) {
//	System.out.println(XYZ);
//	if(!XYZ.equals(parentHandle)) {
//		driver.switchTo().window(XYZ);
//		Thread.sleep(5000);
//	WebElement searchBox=driver.findElement(By.xpath("//input[@class='form-control find-input dynamic-text']"));
//	searchBox.sendKeys("Python");
//	WebElement course = driver.findElement(By.xpath("(//div[@class='zen-course-list'])[2]"));
//	course.click();
//	Thread.sleep(5000);
//	driver.close();
//	}}
//	driver.switchTo().window(parentHandle);
//	Thread.sleep(3000);
//	driver.findElement(By.id("name")).sendKeys("Akshay");
//	driver.findElement(By.id("confirmbtn")).click();
//	Thread.sleep(3000);
//	driver.quit();
		
//		String parentWindow=driver.getWindowHandle();
//		System.out.println("parent window handle is :" + parentWindow);
//		
//		WebElement clickButton = driver.findElement(By.id("openwindow"));
//		clickButton.click();
//		
//		Set<String> handles=driver.getWindowHandles();
//		for(String H:handles) {
//			System.out.println(H);
//			if(!H.equals(parentWindow)) {
//				driver.switchTo().window(H);
//				Thread.sleep(3000);
//				WebElement searchBar = driver.findElement(By.xpath("//input[@class='form-control find-input dynamic-text']"));
//				searchBar.sendKeys("Cypress");
//				WebElement searchIcon= driver.findElement(By.xpath("//button[@class='find-course search-course']"));
//				searchIcon.click();
//				Thread.sleep(3000);
//				WebElement clickCourse= driver.findElement(By.xpath("//div[@class='zen-course-list']"));
//				clickCourse.click();
//				Thread.sleep(3000);
//			}
//		}
		
		String parentHandle = driver.getWindowHandle();
		System.out.println("Parent Handle String is :" + parentHandle);
		
		WebElement Button = driver.findElement(By.id("openwindow"));
		Button.click();
		
		Set<String> allHandles = driver.getWindowHandles();
		for(String H:allHandles) {
			System.out.println(H);
			
			if(!H.equals(parentHandle)) {
				driver.switchTo().window(H);
				WebElement searchBox = driver.findElement(By.xpath("//input[@class='form-control find-input dynamic-text']"));
				searchBox.sendKeys("JavaScript");
				WebElement clickSearch = driver.findElement(By.xpath("//button[@class='find-course search-course']"));
				clickSearch.click();
				Thread.sleep(5000);
			}
		}
		
		String parenthandel=driver.getWindowHandle();
		System.out.println(parenthandel);
		
		WebElement button=driver.findElement(By.id("openwindow"));
		button.click();
		
		Set <String> allhandles=driver.getWindowHandles();
		for(String H:allHandles) {
			if(!H.equals(parenthandel)) {
				driver.switchTo().window(H);
			}
		}
		
		
	
	}}

	

