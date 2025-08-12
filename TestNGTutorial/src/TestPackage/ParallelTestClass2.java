package TestPackage;

import org.testng.annotations.Test;

public class ParallelTestClass2 {
  @Test
  public void testMethod1() throws InterruptedException {
	  System.out.println("class2----method1----statement1");
	  Thread.sleep(6000);
	  System.out.println("class2----method1----statement2");

  }
  @Test
  public void testMethod2() throws InterruptedException {
	  System.out.println("class2----method2----statement1");
	  Thread.sleep(6000);
	  System.out.println("class2----method2----statement2");
  }
}
