package Com.ActiTime.TestScripts;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Com.ActiTime.Generic.BaseClass;

@Listeners(Com.ActiTime.Generic.ListenerImplementions.class)
public class ProjectModule extends BaseClass
{
	@Test
	public void CreateProject()
	{
		Reporter.log("Create Project", true);
	}
	
	@Test
	public void ModifyProject()
	{
		Reporter.log("Modify Project", true);
	}
	
	@Test
	public void DeleteProject()
	{
		Reporter.log("Delete Project", true);
	}

}
