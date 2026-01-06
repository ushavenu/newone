package Registration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class paper {
@Test
public void paperapplication() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.papersource.com/cart");
	Thread.sleep(10000);
	driver.findElement(By.xpath("(//button[@aria-label='Close'])[1]")).click();
	
	driver.findElement(By.xpath("//a[@class='header__menu-title block h6']")).click();
	driver.findElement(By.xpath("//a[@class='h6 mega-menu__sublink-title']")).click();
	
	WebElement ele = driver.findElement(By.xpath("//img[@class='product-card__image product-card__image--primary  aspect-natural']"));
	Actions act=new Actions(driver);
	act.moveToElement(ele);
	driver.findElement(By.xpath("//button[@class='product-card__quick-add-button']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@name='checkout']")).click();
	
	
	
}
}
