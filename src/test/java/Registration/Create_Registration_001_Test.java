package Registration;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import generic_Utility.Baseclass;
import object_Repository.Register;
import object_Repository.RegisterDetailsPage;
import object_Repository.chechoutpage;
import object_Repository.demowebshoppage;
import object_Repository.registrationcompletionpage;
import objectrepository.desktoppage;
import objectrepository.productinfopage;

public class Create_Registration_001_Test  extends Baseclass{
	@Test
	public void createOrganization() throws InterruptedException, EncryptedDocumentException, IOException
	{
		Register reg=new Register(driver);
		reg.getRegisterlink().click();
	
		RegisterDetailsPage regdetail=new RegisterDetailsPage(driver);
		regdetail.getFemalebtn().click();
		regdetail.getFirstnametxtfld().sendKeys("cherry");
		regdetail.getLastnametxtfld().sendKeys("chubby");
		regdetail.getEmailnametxtfld().sendKeys("tuyhroiotu@gamil.com");
		regdetail.getPasswordtxtfld().sendKeys("cherry@1234");
		regdetail.getConfmpasswordtxtfld().sendKeys("cherry@1234");
		
		regdetail.getRegtrbtn().click();
				
		registrationcompletionpage rc=new registrationcompletionpage(driver);
		rc.getContinuebtn().click();
		
		demowebshoppage dp=new demowebshoppage(driver);
		wutil.movetoelement(driver, dp.getCompterlink());
		dp.getDesktoplink().click();
	
		desktoppage dtp=new desktoppage(driver);
		dtp.getAddtocartbtn().click();
		
		
		productinfopage pf=new productinfopage(driver);
		pf.getAddtocartproduct().click();
		String displaymsg = pf.getMsg().getText();
		System.out.println(displaymsg);
		
		Assert.assertEquals(displaymsg, "The product has been added to your shopping cart","msg not displayed");
		Reporter.log(displaymsg,true);
		Thread.sleep(12000);
		dp.getShoppingcartlink().click();
		
		driver.findElement(By.xpath("//input[@id='termsofservice']")).click();
		driver.findElement(By.xpath("//button[@id='checkout']")).click();
		
		chechoutpage cp=new chechoutpage(driver);
		//cp.getCountrydropdown().click();
		wutil.selectDropDown(cp.getCountrydropdown(),"United States");
		cp.getCityElement().sendKeys("hyg");
		cp.getAddr1().sendKeys("abc");
		cp.getAddr2().sendKeys("xyz");
		cp.getZipcodElement().sendKeys("345");
		cp.getPhnumber().sendKeys("8987678987");
		cp.getFaxElement().sendKeys("678");
		cp.getContinuebtn().click();
		
		cp.getAddresscontinuebtn().click();
		cp.getShippcontinuebtn().click();
		cp.getPaymentcontintebtn().click();
		cp.getPaymentinfobtn().click();
		cp.getConfornorderbtn().click();
		
		String ordernum = driver.findElement(By.xpath("//ul[@class='details']/li[1]")).getText();
		System.out.println(ordernum);
		
		xlutill.setdataintoExcel("Sheet1", 1, 3, ordernum);
	}
	
}

