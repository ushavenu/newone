package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterDetailsPage {

	@FindBy(xpath = "//input[@id='gender-female']")
	private WebElement femalebtn;
	
	@FindBy(id = "FirstName")
	private WebElement firstnametxtfld;
	
	@FindBy(id = "LastName")
	private WebElement lastnametxtfld;
	
	@FindBy(id = "Email")
	private WebElement emailnametxtfld;
	
	@FindBy(id = "Password")
	private WebElement passwordtxtfld;
	
	@FindBy(id = "ConfirmPassword")
	private WebElement confmpasswordtxtfld;
	
	@FindBy(id = "register-button")
	private WebElement regtrbtn;
	
	
	public RegisterDetailsPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}

	
	
	public WebElement getFirstnametxtfld() {
		return firstnametxtfld;
	}



	public WebElement getLastnametxtfld() {
		return lastnametxtfld;
	}



	public WebElement getEmailnametxtfld() {
		return emailnametxtfld;
	}



	public WebElement getPasswordtxtfld() {
		return passwordtxtfld;
	}



	public WebElement getConfmpasswordtxtfld() {
		return confmpasswordtxtfld;
	}



	public WebElement getRegtrbtn() {
		return regtrbtn;
	}



	public WebElement getFemalebtn() {
		return femalebtn;
	}
	
}
