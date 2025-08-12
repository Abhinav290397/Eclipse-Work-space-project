package SELENIUM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Chromedriver_Widows {
//public static void main(String[] args) {
//	System.setProperty("webdriver.chromedriver", "/C:/Users/dell/Downloads/chromedriver-win64");
//WebDriver driver=new ChromeDriver();
//	String baseURL="https://www.google.com";
//	driver.get(baseURL);
//}
//}
	public static void main(String[] args) {
		System.setProperty("webdriver.chromedriver", "/C:/Users/dell/Downloads/chromedriver-win64");
		WebDriver driver = new ChromeDriver();
		String baseURL = "amazon.com";
		driver.get(baseURL);
		
	}
}