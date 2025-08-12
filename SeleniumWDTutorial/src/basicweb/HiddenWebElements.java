package basicweb;

import static org.junit.Assert.*;
import org.openqa.selenium.interactions.Actions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class HiddenWebElements {
	WebDriver driver;
	String baseURL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.letskodeit.com/practice";
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(3000);
		driver.quit();
	}

	@Test
	public void test() throws Exception {()
		driver.get(baseURL);
		WebElement element = driver.findElement(By.id("displayed-text"));
		System.out.println("Text box is displayed" + element.isDisplayed());

		Thread.sleep(3000);

		WebElement clickHide = driver.findElement(By.id("hide-textbox"));
		clickHide.click();
		System.out.println("Text box is displayed" + element.isDisplayed());

		Thread.sleep(3000);

		WebElement clickShow = driver.findElement(By.id("show-textbox"));
		clickShow.click();
		System.out.println("Text box is displayed" + element.isDisplayed());
	}
//		@Test
//		public void test1() throws Exception {()
//			driver.get(baseURL);
//		webElement mainButton= driver.findElement(By.id("mousehover"));
//		Actions action=new Action(driver);
//		action.moveToElement(mainButton).perform();
//		Thread.sleep(3000);
//		WebElement hoverOption1=driver.findElement(By.xpath("//div[@class='mouse-hover-content']"));
//		hoverOption1.click();
//		
//
//	}
}
