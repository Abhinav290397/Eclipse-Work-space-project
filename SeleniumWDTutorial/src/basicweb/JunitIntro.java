package basicweb;

import static org.junit.Assert.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JunitIntro {
	WebDriver driver;
	String baseurl;

	@Before
	public void setUp() throws Exception{
		driver = new ChromeDriver();
		baseurl = "https://www.letskodeit.com/practice";
		driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);

	}

	@After
	public void tearDown() throws Exception {
		Thread.sleep(2000);
		driver.quit();
		System.out.println("Quitting browser");
	}

	/*
	 * @Test public void Test1() throws Exception {
	 * 
	 * driver.get(baseurl);
	 * driver.findElement(By.id("email")).sendKeys("akshaymathur@gmail.com");
	 * driver.findElement(By.id("pass")).sendKeys("Abcdef@123");
	 * driver.findElement(By.xpath("//*[text()='Forgotten password?']")).click(); //
	 * driver.findElement(By.name("login")).click(); String TitleOfWebPage =
	 * driver.getTitle(); System.out.println("Title of page " + TitleOfWebPage);
	 * 
	 * String CurrentURL = driver.getCurrentUrl();
	 * System.out.println("Current URL is " + CurrentURL);
	 * 
	 * driver.navigate().to(baseurl); String currentURL = driver.getCurrentUrl();
	 * System.out.println(currentURL); driver.navigate().back(); Thread.sleep(4000);
	 * driver.navigate().forward(); String currURL = driver.getCurrentUrl();
	 * System.out.println("Current URL is : " + currURL); String
	 * pageSource=driver.getPageSource(); System.out.println("Page source is " +
	 * pageSource); }
	 */

	/*@Test
	//Radio Button and CheckBox
	public void Test2() throws Exception {
		driver.get(baseurl);
		WebElement BMWRadioButton = driver.findElement(By.id("bmwradio"));
		BMWRadioButton.click();

		Thread.sleep(3000);
		WebElement BENZRadioButton = driver.findElement(By.id("benzradio"));
		BENZRadioButton.click();

		Thread.sleep(3000);
		WebElement HondaCheckBox = driver.findElement(By.id("hondacheck"));
		HondaCheckBox.click();

		Thread.sleep(3000);
		WebElement BenzCheckBox = driver.findElement(By.id("benzcheck"));
		BenzCheckBox.click();
		
		if(BMWRadioButton.isSelected()){
			System.out.println("BMW radio button is selectes? " + BMWRadioButton.isSelected());
		}
		else
			System.out.println("BMW radio button is not selected");

		System.out.println("Benz radio button is selectes? " + BENZRadioButton.isSelected());
		System.out.println("Honda checkBox is selectes? " + HondaCheckBox.isSelected());
		System.out.println("Benz checkBox is selectes? " + BenzCheckBox.isSelected());


	}*/

	@Test
	//List of WebElements and Manipulate it
	
	public void Test3() throws Exception{
		boolean isChecked=false;
		driver.get(baseurl);
		List <WebElement> radioButtons=driver.findElements(By.xpath("//input[contains(@type,'radio')and contains (@name,'cars')]"));
		int size= radioButtons.size();
		System.out.println("Size of the List is : " + size);
		for (int i=0; i<=size; i++) {
			isChecked=radioButtons.get(i).isSelected();
			if(!isChecked) {
				radioButtons.get(i).click();
				Thread.sleep(3000);
		}
		
		
	}}

}
