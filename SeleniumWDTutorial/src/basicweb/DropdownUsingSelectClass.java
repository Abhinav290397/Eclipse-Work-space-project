package basicweb;

import static org.junit.Assert.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownUsingSelectClass {
	WebDriver driver;
	String baseURL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.amazon.in/ref=nav_logo";
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();
	}

	@Test
	public void dropDown1() throws Exception {
		driver.get(baseURL);
		WebElement elemeeeent= driver.findElement(By.id("searchDropdownBox"));
		Select sele= new Select(elemeeeent);
		
		Thread.sleep(3000);
		sele.selectByValue("honda");
		
		Thread.sleep(3000);
		sele.selectByIndex(1);
		
		Thread.sleep(3000);
		sele.selectByVisibleText("BMW");
		
		//Check the no. of option present in dropdown
		
		List <WebElement> dropdown=sele.getOptions();
		
		int size=dropdown.size();
		System.out.println("no. of options in DD is :" + size);
		
		// print the all options in dropdown
		for (int i=0;i<=size;i++)
		{
			String optionsName=dropdown.get(i).getText();
			System.out.println("names of thr options in DD are :" + optionsName);
		}
		}

		
	@Test
	public void dropDown() throws Exception {
		driver.get(baseURL);
		WebElement element = driver.findElement(By.id("searchDropdownBox"));
		Select sele = new Select(element);

		Thread.sleep(2000);
		sele.selectByValue("search-alias=stripbooks");

		Thread.sleep(2000);
		sele.selectByIndex(5);

		Thread.sleep(2000);
		sele.selectByVisibleText("All Categories");

		List<WebElement> dropdown = sele.getOptions();
		int size = dropdown.size();
		System.out.println("size of dropdown is:" + size);

		for (int i = 0; i < size; i++) {
			String Name = dropdown.get(i).getText();
			System.out.println("Option names are: " + Name);
		}
	}

}