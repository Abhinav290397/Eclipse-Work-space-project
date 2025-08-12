
package TsetClasses;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class NewTestDataProvider {
	@DataProvider(name="provider")
	public Object [][] getdata()
	{
		return new Object[][]
				{{"maudi","A6"},{"Maruti","800"},{"Renault","Kwid"}} ;
		}
	
	
  @Test(dataProvider = "provider")
  public void testmetod(String input1, String input2) {
	  System.out.println(input1);
	  System.out.println(input2);

  }

}
