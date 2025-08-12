package basicweb;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class JUnitBasics {

	@BeforeClass
	public static void beforeClass()throws Exception{
		System.out.println("run only once before class");
	}
	@AfterClass
	public static void afterClass()throws Exception{
		System.out.println("run only once after the class");
	}
	@Before
	public void before() {
		System.out.println("runs before each method/Test");
	}
	@After
	public void after() {
		System.out.println("runs after each method/Test");
	}
	
	@Test
	public void test1() {
		System.out.println("test 1");
	}
	@Test
	public void test2() {
		System.out.println("test 2");
	}
}

