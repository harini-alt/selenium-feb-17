package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class demoshop_css {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver  driver;
	     driver = new EdgeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     
	
	        driver.findElement(By.cssSelector("a.ico-register")).click();

	        driver.findElement(By.cssSelector("input#gender-female")).click();

	        
	        driver.findElement(By.cssSelector("input#FirstName")).sendKeys("Harini");

	        
	        driver.findElement(By.cssSelector("input#LastName")).sendKeys("Boddu");

	      
	        driver.findElement(By.cssSelector("input#Email")).sendKeys("harini" + System.currentTimeMillis() + "@mail.com");

	      
	        driver.findElement(By.cssSelector("input#Password")).sendKeys("Test@123");

	     
	        driver.findElement(By.cssSelector("input#ConfirmPassword")).sendKeys("Test@123");

	        // Click Register button
	        driver.findElement(By.cssSelector("input#register-button")).click();

	        // Optional: Log success
	        WebElement successMessage = driver.findElement(By.cssSelector("div.result"));
	        System.out.println("Registration Message: " + successMessage.getText());

	        
	        driver.quit();
	    }
	     
	     
	    
        

	}


