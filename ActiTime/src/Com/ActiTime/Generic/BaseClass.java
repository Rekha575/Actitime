package Com.ActiTime.Generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class BaseClass {
	
		public static WebDriver driver;
		FileLib f = new FileLib();
		
		@BeforeClass
		public void openBrowser () throws IOException 
		{
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			String url = f.readPropertyData("Url");
			driver.get(url);
			Reporter.log("OpenBrowser",true) ;
		}
		
		@BeforeMethod
        public void login() throws IOException 
		{
			String userName = f.readPropertyData("UserName");
            driver.findElement(By.id("username")).sendKeys(userName);
            String password = f.readPropertyData("Password");
            driver.findElement(By.name("pwd")).sendKeys(password);
            driver.findElement(By.xpath("//div[text()='Login ']")).click();
            Reporter.log("Login",true);
		}
		
		@AfterMethod
		public void logout () 
		{
			driver.findElement(By.id("logoutLink")).click();
			Reporter.log("Logout",true);
		}
		
		@AfterClass
		public void closeBrowser () 
		{
			driver.quit();
			Reporter.log("Close Browser", true);
		}
	}
	

