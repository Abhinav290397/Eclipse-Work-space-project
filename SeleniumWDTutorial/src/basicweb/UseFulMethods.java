package basicweb;


import static org.junit.Assert.*;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.lang.model.element.Element;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UseFulMethods {
	WebDriver driver;
	String letsKode_URL;
	String expedia_URL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		letsKode_URL = "https://letskodeit.teachable.com/pages/practice";
		expedia_URL = "https://www.expedia.co.in/";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// implicit wait example
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(3000);
		driver.quit();
	}

//	@Test
//	public void test() throws Exception {
//		driver.get(letsKode_URL);
//		WebElement Element = driver.findElement(By.xpath("//*[@class='headline']"));
//		// Get text value of WebElement
//		String Text = Element.getText();
//		System.out.println("Text in the webelement is: " + Text);
//		// Get attribute value of WebElement
//		String attribute = Element.getAttribute("class");
//		System.out.println("attribute 'class' value is:" + attribute);
//		Thread.sleep(3000);
//	}

	// Explicit wait
	//@Test
//	public void test1() throws Exception {
//		driver.get(letsKode_URL);
//		WebElement clickLogin = driver.findElement(By.linkText("Login"));
//		clickLogin.click();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user_email")));
//		emailField.sendKeys("test");
//	}

	// Date selection in Calendar (generic method)

	@Test
	public void test2() throws Exception {
		driver.get(expedia_URL);
		driver.findElement(By.xpath("//span[contains(text(),'Flights')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@data-stid='uitk-date-selector-input1-default']")).click();
		WebElement CalMonth = driver
				.findElement(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-right']"));
List<WebElement> avaiDates=CalMonth.findElements(By.className("uitk-day"));
System.out.println(avaiDates);
	}
}
