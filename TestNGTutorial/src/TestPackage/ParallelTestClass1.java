package TestPackage;

import org.testng.annotations.Test;

public class ParallelTestClass1 {
  @Test
  public void testMethod1() throws InterruptedException {
	  System.out.println("Class1---method1----Statement1");
	  Thread.sleep(6000);
	  System.out.println("Class1----method1----Statement2");
  }
  
  @Test
  public void testMethod2() throws InterruptedException {
	  System.out.println("Class1---method2----Statement1");
	  Thread.sleep(6000);
	  System.out.println("Class1----method2----Statement2");
  }
}
