package object_Repository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registrationcompletionpage {

	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement continuebtn;
	
	public registrationcompletionpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getContinuebtn() {
		return continuebtn;
	}
	
	
}
