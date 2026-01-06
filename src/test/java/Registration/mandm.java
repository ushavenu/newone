package Registration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class mandm {
@Test
public void ecommerce() throws InterruptedException
{
	 ChromeOptions options = new ChromeOptions();

	   
     options.addArguments("--disable-popup-blocking");
  
     WebDriver driver = new ChromeDriver(options);
	
	driver.manage().window().maximize();
	driver.get("https://www.mandmdirect.com/");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	try {
        
        WebElement acceptCookies = driver.findElement(By.id("onetrust-accept-btn-handler"));
        acceptCookies.click();
        System.out.println("Cookies accepted successfully!");
    } catch (Exception e) {
        System.out.println("No cookie popup found or already accepted.");
    }
	 Thread.sleep(5000);
	 try {
         WebElement dismissBtn = wait.until(
             ExpectedConditions.elementToBeClickable(By.cssSelector("button[aria-label='Close']"))
         );
         dismissBtn.click();
         System.out.println("✅ Dismissed newsletter popup.");
     } catch (Exception e) {
         System.out.println("⚠️ No newsletter popup found.");
     }
	 
	 //driver.findElement(By.id("womens")).click();
	 
	 driver.findElement(By.xpath("//a[@class='myAccount']")).click();
	 //driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
	 
	 driver.findElement(By.xpath("(//span[@class='checkmark'])")).click();
	 driver.findElement(By.id("EmailAddress")).sendKeys("ushavenusss225@gmail.com");
	// driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("ushavenus225@123");
	 driver.findElement(By.xpath("//button[text()='Continue']")).click();
	
	 Thread.sleep(2000);
	 WebElement title = driver.findElement(By.id("CardholderDetails_CardholderName_Salutation"));
	// driver.findElement(By.xpath("//select[@class='input-medium, ']")).click();
	 Select sel=new Select(title);
	 sel.selectByIndex(2);
	 
	 driver.findElement(By.id("CardholderDetails_CardholderName_FirstName")).sendKeys("ush");
	 driver.findElement(By.id("CardholderDetails_CardholderName_Surname")).sendKeys("gowda");
	 
	 driver.findElement(By.id("CustomerDetails_Mobile")).sendKeys("9945368998");
	 
	 driver.findElement(By.id("CustomerDetails_ConfirmEmailAddress")).sendKeys("ushavenusss225@gmail.com");
	 
	 driver.findElement(By.id("CardholderDetails_FindAddress_PostCode")).sendKeys("+44");
	 
	 driver.findElement(By.id("SignUpDetails_Password")).sendKeys("usha@1234");
	 driver.findElement(By.id("cardholder-manual-address")).click();
	 
	 driver.findElement(By.id("CardholderDetails_Address_AddressLine1")).sendKeys("95 Nenthead Road");
	 
	 driver.findElement(By.id("CardholderDetails_Address_Town")).sendKeys("High Callerton");
	 
	 driver.findElement(By.id("CardholderDetails_Address_PostCode")).sendKeys("NE20 7NJ");
	 
	 driver.findElement(By.xpath("//button[text()='Sign Up Now']")).click();
	 driver.findElement(By.xpath("//input[@value='Continue Shopping']")).click();
	 
	 
}
}
