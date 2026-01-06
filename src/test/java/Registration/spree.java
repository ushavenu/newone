package Registration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class spree {
@Test
public void ecommerce() throws InterruptedException
{
	//ChromeOptions opt=new ChromeOptions();
	//opt.addArguments("--disable notifications--");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.spreecommerce.org/");
	driver.findElement(By.xpath("(//*[local-name()='svg'])[5]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[text()='Sign Up']")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("user_email")).sendKeys("usha17@gmail.com");
	
driver.findElement(By.id("user_password")).sendKeys("usha@123");
	Thread.sleep(2000);
driver.findElement(By.id("user_password_confirmation")).sendKeys("usha@123");
Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@value='Sign Up']")).click();
	Thread.sleep(2000);
	//Alert popup = driver.switchTo().alert();
	//popup.accept();
	
	driver.findElement(By.xpath("//span[text()='Fashion']")).click();
	driver.findElement(By.xpath("//span[text()='T-Shirts']")).click();
}
}
