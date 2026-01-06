package generic_Utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class WebDriverUtility {
	@Test
	public void waitforpagetoload(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	public void waitforelement(WebDriver driver,WebElement ele)
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		ele.click();
	}


	public void selectDropDown(WebElement element,String text)
	{
		Select sel=new Select(element);
		sel.selectByVisibleText(text);
	}
	public void switchtoWindow(WebDriver driver,String expurl)
	{
		Set<String> ids = driver.getWindowHandles();
		for(String id:ids)
		{
		driver.switchTo().window(id);
		String acturl = driver.getCurrentUrl();
		if(acturl.contains(expurl))
			break;
		}
	}

	public void movetoelement(WebDriver driver,WebElement ele)
	{
		Actions act=new Actions(driver);
		act.moveToElement(ele).perform();
	}

}
