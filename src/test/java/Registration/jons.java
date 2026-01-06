package Registration;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class jons {
	
@Test
public void search() throws InterruptedException
{

     
     
     ChromeOptions options = new ChromeOptions();

   
     options.addArguments("--disable-popup-blocking");
  
     WebDriver driver = new ChromeDriver();
     driver.get("https://www.tgjonesonline.co.uk/");
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

     try {
        
         WebElement rejectBtn = wait.until(
             ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Reject All Cookies']"))
         );
         rejectBtn.click();
         System.out.println("Rejected cookies successfully.");
     } catch (Exception e) {
         System.out.println("No cookie banner found.");
     }
//     driver.findElement(By.xpath("//a[@id='dropdownMenuLink']")).click();
//     driver.findElement(By.xpath("//a[text()='Sign In or Register']")).click();
     driver.findElement(By.xpath("(//a[text()='Books'])[1]")).click();
     
     driver.findElement(By.xpath("//p[@id='FGRYW5']")).click();
     Thread.sleep(20000);
     
     Actions act=new Actions(driver);
     act.sendKeys(Keys.TAB).click().perform();
     System.out.println("tab action performed");
     
//     driver.findElement(By.xpath("(//a[text()='Fiction'])[1]")).click();
//     
//     driver.findElement(By.xpath("//a[text()='Classics']")).click();
//     
//     driver.findElement(By.xpath("(//a[text()='Dr Jekyll and Mr Hyde']/../..//a[text()='Add to basket'])[1]")).click();
//     
     
      }
 
	
}

