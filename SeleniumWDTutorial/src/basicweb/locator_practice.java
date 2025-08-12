package basicweb;

import java.util.concurrent.TimeUnit;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator_practice {
	
@Test
	public  static void main(String[] args) throws Exception {	
		WebDriver driver;
		driver = new ChromeDriver();
		String baseURL = "https://learn.letskodeit.com/p/practice";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(baseURL);
		WebElement button = driver.findElement(By.partialLinkText("prac"));
		driver.findElement(By.id);
		button.click();
		Thread.sleep(5000);
		driver.quit();
		
	}
}
