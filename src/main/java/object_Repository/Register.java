package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {

	@FindBy(xpath = "//a[text()='Register']")
      private WebElement registerlink;

	public Register(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getRegisterlink() {
		return registerlink;
	}
	
	

}
