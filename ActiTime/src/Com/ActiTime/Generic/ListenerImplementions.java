package Com.ActiTime.Generic;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerImplementions extends BaseClass implements ITestListener
{

	@Override
	public void onTestStart(ITestResult result) 
	{
		String name = result.getName();
		Reporter.log(name +" has been Started", true);
	}

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		String name = result.getName();
		Reporter.log(name+" has been passed", true);
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		//getName() is used to get the name of the method that has been executed
		String name = result.getName();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name+".png");
		try 
		{
			FileUtils.copyFile(temp, dest);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		String name = result.getName();
		Reporter.log(name + " has been Skipped", true);
	}
}
