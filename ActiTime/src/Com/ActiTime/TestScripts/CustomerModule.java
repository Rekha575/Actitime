package Com.ActiTime.TestScripts;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Com.ActiTime.Generic.BaseClass;

@Listeners(Com.ActiTime.Generic.ListenerImplementions.class)
public class CustomerModule extends BaseClass
{
	@Test
	public void CreateCustomer()
	{
		Assert.fail();
		Reporter.log("Create Customer",true);
	}
	
	@Test
	public void ModifyCustomer()
	{
		Reporter.log("Modify Customer",true);
	}
	
	@Test
	public void DeleteCustomer()
	{
		Reporter.log("Delete Customer",true);
	}

}
