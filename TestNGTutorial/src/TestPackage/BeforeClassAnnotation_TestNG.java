package TestPackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class BeforeClassAnnotation_TestNG {
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("/nThis rus before every method");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("/nThis rus after every method");
	}

	@BeforeClass
	public void beforeClass() {
	System.out.println("/nThis will run before class");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("/nThis will run a class");

	}

	
	@Test (priority=1)
	public void testMethod1() {
		System.out.println("running method1");
	}

	@Test (priority=0)
	public void testMethod2() {
		System.out.println("running method2");
	}
}
