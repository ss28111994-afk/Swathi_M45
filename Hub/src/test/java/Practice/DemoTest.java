package Practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoTest 
{
	@Test (groups= "smoke")
	public void FruitTest()
	{
		Reporter.log("Apple", true);
		
	}
}
