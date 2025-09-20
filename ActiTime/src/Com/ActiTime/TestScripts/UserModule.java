package Com.ActiTime.TestScripts;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Com.ActiTime.Generic.BaseClass;

@Listeners(Com.ActiTime.Generic.ListenerImplementions.class)
public class UserModule extends BaseClass
{
	@Test
	public void CreateUser()
	{
		Reporter.log("Create User", true);
	}
	
	@Test
	public void ModifyUser()
	{
		Reporter.log("Modify User", true);
	}
	
	@Test 
	public void DeleteUser()
	{
		Reporter.log("Delete User", true);
	}
}
