package basicweb;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromedriverWindows {

	public static void main(String[] args) {

		//System.setProperty("webdriver.chrome.driver","C:\\Users\\dell\\eclipse-workspace\\libs\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String baseURL = "https://www.youtube.com/";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(baseURL);
		/*driver.findElement(By.xpath("//input[@id='search']")).sendKeys("worldAffairsByPrashantDhawan");
		driver.findElement(By.xpath("//input[@id='search']")).sendKeys(Keys.ENTER);*/
		driver.findElement(By.partialLinkText("Live")).click();
	}
}
 