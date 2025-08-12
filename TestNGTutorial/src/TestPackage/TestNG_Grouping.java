package TestPackage;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class TestNG_Grouping {

	@BeforeClass
	public void beforeclass() {
		System.out.println("run before class");}
    @AfterClass
	public void afterclass() {
		System.out.println("run after class");}
	

	@Test(enabled = true)
	@Parameters({"browser", "OS"})
	public void testRenault(String browser, String OS) {
		System.out.println("Browser is: " + browser);
		System.out.println("Operating system is:" + OS);
	}

	@Test(timeOut = 100)//test case fail due to more sleep time than the timeout
	public void testMaruti() throws InterruptedException {
		System.out.println("run test maruti");
		Thread.sleep(200);
	}
	@Test
	public void testAudi() {
		System.out.println("run test audi");
	}
	@Test
	public void testHyundai() {
		System.out.println("run test hyundai");
	}
}
