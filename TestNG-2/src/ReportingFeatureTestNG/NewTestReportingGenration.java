package ReportingFeatureTestNG;

import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class NewTestReportingGenration {
	String BaseURL;
	WebDriver driver;
	ExtentReports report;
	ExtentTest test;


	@BeforeClass
	public void beforeClass() {
		report=new ExtentReports("//Users//dell//Desktop//testreport.html");
		test=report.startTest("Verify welome text");
		driver = new ChromeDriver();
		BaseURL = "http://www.letskodeit.com";
          //maximize windows
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(BaseURL);
		test.log(LogStatus.INFO, "Browser started");
	}
	
	@AfterClass
	public void afterClass() throws InterruptedException {
		Thread.sleep(8000);
		driver.quit();
	}
	
	@Test
	public void Login() throws Exception {
		WebElement SignInLink = driver.findElement(By.xpath("//a[contains(text(),'Sign In')]"));
		SignInLink.click();
		test.log(LogStatus.INFO, "signin");
		WebElement emailfield = driver.findElement(By.xpath("//input[@tabindex='4']"));
		emailfield.sendKeys("test@email.com");
		WebElement passfield = driver.findElement(By.xpath("//input[@tabindex='5']"));
		passfield.sendKeys("abcabc");
		WebElement loginButton = driver.findElement(By.xpath("//button[@tabindex='7']"));
		loginButton.click();
		WebElement verifypage = driver.findElement(By.xpath("//*[contains(text(),'My Courses ')]"));
        Assert.assertEquals(verifypage, verifypage);
		//OR Assert.assertTrue(verifypage!=null);
		System.out.println("Login in successfully");
	}
	
}
