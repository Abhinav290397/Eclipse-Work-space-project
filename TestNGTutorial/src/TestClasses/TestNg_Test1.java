package TestClasses;

import org.testng.Assert;
import org.testng.annotations.Test;
import TestPackage.TestClassTestNgclass;

public class TestNg_Test1 {

	@Test
	public void testMethod1() {
		TestClassTestNgclass obj = new TestClassTestNgclass();
		int result = obj.sumOfTwoNumber(1, 4);
		System.out.println("result of thr test method is:" + result);
		Assert.assertEquals(result, 5);
	}

	@Test
	public void testMethod3() {
		TestClassTestNgclass obj = new TestClassTestNgclass();
		int result = obj.sumOfTwoNumber(1, 6);
		System.out.println("result of thr test method3 is:" + result);
		Assert.assertEquals(result, 7);

	}

	@Test
	public void testMethod2() {
		TestClassTestNgclass obj = new TestClassTestNgclass();
		int result = obj.sumOfTwoNumber(6, 4);
		System.out.println("result of thr test method2 is:" + result);
		Assert.assertEquals(result, 10);
	}
	@Test
	public void testMethod4() {
		TestClassTestNgclass obj= new TestClassTestNgclass();
		String expected="Hello World";
		String result=obj.addStrings("Hello", "World");
		System.out.println("Assert passed");
		Assert.assertEquals(result, expected);
		
	}
}