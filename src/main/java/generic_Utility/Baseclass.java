package generic_Utility;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


import generic_Utility.ExcelUtility;
import  generic_Utility.FileUtility;

import  generic_Utility.WebDriverUtility;


public class Baseclass {
	public  static WebDriver driver;
	//public DataBaseUtility dbutil=new DataBaseUtility();
	public FileUtility futil=new FileUtility();
	public ExcelUtility xlutill=new ExcelUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	
	
	
	@BeforeSuite
	public void dataBaseConnection()
	{
		System.out.println("-----DB connected-----");
	}
	
	@BeforeClass
	public void openBrowserandenterurl() throws IOException
	{ 
		
	String Browser = futil.getBrowser();
	
	if(Browser.equals("chrome"))
		driver=new ChromeDriver();
	else if(Browser.equals("edge"))
		driver=new EdgeDriver();
	else if(Browser.equals("firefox"))
		driver=new FirefoxDriver();
	else {
		driver=new ChromeDriver();
	}
	
		wutil.waitforpagetoload(driver);
		driver.manage().window().maximize();
		driver.get(futil.geturl());	
		System.out.println("----------BC---------");
	}
	
//	@BeforeMethod
//	public void login() throws IOException
//	{ 
//driver.manage().window().maximize();
//		Loginpage lpLoginpage=new Loginpage(driver);
//		String username = futil.getusername();
//		System.out.println(username);
//		String password = futil.getpassword();
//		System.out.println(password);
//		lpLoginpage.logintoapp(username,password);
//		System.out.println("----------BM---------");
//	}
	@AfterMethod
	//public void logout() throws InterruptedException
	//{
//	Homepage hp=new Homepage(driver);
//	wutil.movetoelement(driver, hp.getUsericon());
//	//	hp.getUsericon().click();
//	Thread.sleep(1500);
////	wutil.movetoelement(driver, hp.getSignoutbtn());
//	hp.getSignoutbtn().click();
//		System.out.println("----------AM---------");
//	}
	
	@AfterClass
	public void closeBrowser()
	{
//		driver.close();
		System.out.println("----------AC---------");
	}
	
    @AfterSuite
    public void closedatabaseconn() throws SQLException
    {
//	dbutil.closedatabaseconn();
	System.out.println("-----DB closed----");
    	
    }
    
}
