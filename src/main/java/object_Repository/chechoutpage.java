package object_Repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class chechoutpage {

	@FindBy(xpath = "//select[@id='BillingNewAddress_CountryId']")
	private WebElement countrydropdown;
	
	@FindBy(id = "BillingNewAddress_City")
	private WebElement cityElement;
	
	@FindBy(id = "BillingNewAddress_Address1")
	private WebElement addr1;
	
	@FindBy(id = "BillingNewAddress_Address2")
	private WebElement addr2;
	
	@FindBy(id = "BillingNewAddress_ZipPostalCode")
	private WebElement zipcodElement;
	
	@FindBy(id="BillingNewAddress_PhoneNumber")
	private WebElement phnumber;
	
	@FindBy(id="BillingNewAddress_FaxNumber")
	private WebElement faxElement;
	
	@FindBy(xpath = "(//input[@title='Continue'])[1]")
	private WebElement continuebtn;
	
	@FindBy(xpath = "(//input[@class='button-1 new-address-next-step-button'])[2]")
	private WebElement addresscontinuebtn;
	
	@FindBy(xpath = "//input[@class='button-1 shipping-method-next-step-button']")
	private WebElement shippcontinuebtn;
	
	@FindBy(xpath = "//input[@class='button-1 payment-method-next-step-button']")
	private WebElement paymentcontintebtn;
	
	@FindBy(xpath = "//input[@class='button-1 payment-info-next-step-button']")
	private WebElement paymentinfobtn;
	
	
	@FindBy(xpath = "//input[@class='button-1 confirm-order-next-step-button']")
	private WebElement confornorderbtn;
	
	
	
	public chechoutpage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}

	public WebElement getCountrydropdown() {
		return countrydropdown;
	}

	public WebElement getCityElement() {
		return cityElement;
	}

	public WebElement getAddr1() {
		return addr1;
	}

	public WebElement getAddr2() {
		return addr2;
	}

	public WebElement getZipcodElement() {
		return zipcodElement;
	}

	public WebElement getPhnumber() {
		return phnumber;
	}

	public WebElement getFaxElement() {
		return faxElement;
	}

	public WebElement getContinuebtn() {
		return continuebtn;
	}

	public WebElement getAddresscontinuebtn() {
		return addresscontinuebtn;
	}

	public WebElement getShippcontinuebtn() {
		return shippcontinuebtn;
	}

	public WebElement getPaymentcontintebtn() {
		return paymentcontintebtn;
	}

	public WebElement getPaymentinfobtn() {
		return paymentinfobtn;
	}

	public WebElement getConfornorderbtn() {
		return confornorderbtn;
	}
	
	
	
}
