package Day2;


import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class Automationregdemoshop{

	private static final File TargetFile = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			
		
		
		WebDriver driver;
		driver = new EdgeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		//implicit wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//To register
	
		 driver.findElement(By.linkText("Register")).click();
	      
	        driver.findElement(By.id("gender-female")).click();

	        
	        driver.findElement(By.id("FirstName")).sendKeys("chinnu");

	        
	        driver.findElement(By.id("LastName")).sendKeys("Boddu");

	       
	        driver.findElement(By.id("Email")).sendKeys("herrf@gmail.com");

	       
	        driver.findElement(By.id("Password")).sendKeys("456772334");

	        
	        driver.findElement(By.id("ConfirmPassword")).sendKeys("456772334");

	       
	        driver.findElement(By.id("register-button")).click();
	        WebElement resultMsg = driver.findElement(By.className("result"));
	        if(resultMsg.getText().contains("Your registration completed"));
	        
	        
	        driver.findElement(By.xpath("//input[@value='Continue']")).click();
	        driver.findElement(By.linkText("14.1-inch Laptop")).click();

	        
	        
	       
	        
	        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	        driver.findElement(By.partialLinkText("Shopping cart")).click();

	        driver.findElement(By.id("termsofservice")).click();

	        driver.findElement(By.id("checkout")).click();
	         
	        JavascriptExecutor js = (JavascriptExecutor)driver;
	        //by using pixel
	        js.executeScript("window.scrollBy(0,1000)","");

	        
	       
	       //for billing address

            driver.findElement(By.id("BillingNewAddress_CountryId")).sendKeys("India");
            driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Chennai");
            driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("123 Street");
            driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("605301");
            driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9876543210");
            driver.findElement(By.xpath("//input[@value='Continue']")).click();

            
            
            
	        // Wait for billing section to load-explicit
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds((10)));
            Select billingDropdown = new Select(driver.findElement(By.id("billing-address-select")));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("billing-address-select")));
            billingDropdown.selectByIndex(1);

            driver.findElement(By.xpath("//input[@value='Continue']")).click();


;

         
         
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@onclick='Shipping.save()']"))).click();
            driver.findElement(By.xpath("//input[@value='Continue-button']")).click();


            // Shipping Method
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@onclick='ShippingMethod.save()']"))).click();
            driver.findElement(By.xpath("//input[@value='Continue-button']")).click();

            // Payment Method
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@onclick='PaymentMethod.save()']"))).click();
            driver.findElement(By.xpath("//input[@value='Continue-button']")).click();

            // Payment Info
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@onclick='PaymentInfo.save()']"))).click();
            driver.findElement(By.xpath("//input[@value='Continue']")).click();

            // Confirm Order
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@onclick='ConfirmOrder.save()']"))).click();
            driver.findElement(By.xpath("//input[@value='Continue']")).click();

	        //for screenshot
	        TakesScreenshot TS = (TakesScreenshot)driver;
			File sourcefile = TS.getScreenshotAs(OutputType.FILE);
			File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Demo.png");
			sourcefile.renameTo(Targetfile);
			
			
			
			
			System.out.println("Automation Done Successfully");
			driver.quit();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
			
		}
}

			
	        



	        
	        


		
		

	


