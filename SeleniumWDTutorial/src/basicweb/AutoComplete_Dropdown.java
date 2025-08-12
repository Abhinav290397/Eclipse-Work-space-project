package basicweb;

import static org.junit.Assert.*;

import java.time.Duration;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoComplete_Dropdown {
	WebDriver driver;
	String baseURL;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		baseURL = "https://www.goibibo.com/";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(5000);
		driver.quit();
	}

//	@Test
//	public void test() throws Exception {
//		driver.get(baseURL);
//		String partialText = "DEL";
//		String selectText = "New Delhi, India (DEL)";
//
//		driver.findElement(By.xpath("//span[@class='logSprite icClose']")).click();
//
//		WebElement clickInputBox = driver.findElement(By.xpath("(//p[@class='sc-12foipm-20 bhnHeQ'][normalize-space()='Enter city or airport'])[1]"));
//		clickInputBox.click();
//		WebElement textField = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
//		textField.sendKeys(partialText);
//
//		WebElement ulElements = driver.findElement(By.xpath("//ul[@id='autoSuggest-list']"));
//
//		String innerhtmlInfo = ulElements.getAttribute("innerHTML");
//		System.out.println(innerhtmlInfo);
//
	//List<WebElement> liElements = ulElements.findElements(By.tagName("li"));
//		Thread.sleep(3000);
//
//		for (WebElement requiredOption : liElements) {
//
//			if (requiredOption.getText().contains(selectText))
//				System.out.println("Selected Option is :" + requiredOption.getText());
//			requiredOption.click();
//			break;
//		}
//
//	}
@Test
public void test() throws Exception {
	driver.get(baseURL);
	WebElement ulElements= driver.findElement(By.tagName("li"));
	
	
	
}
	
	
	
}
