package day4;

import java.io.File;
import java.time.Duration;

import javax.print.attribute.standard.MediaSize.JIS;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.json.Json;

public class swaglabAuto {

	public static void main(String[] args) throws InterruptedException  {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new EdgeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.saucedemo.com/");
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	     
	     
	     driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
	     driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
	     driver.findElement(By.cssSelector("#login-button")).click();
	   //  Alert myalert = driver.switchTo().alert();
		// myalert.accept();
		 
		 driver.findElement(By.cssSelector("#item_4_title_link > div")).click();
		 JavascriptExecutor js = (JavascriptExecutor)driver;
		 js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	        

	        //  Go to cart
	        driver.findElement(By.className("shopping_cart_link")).click();
	        

	        //  Checkout
	        driver.findElement(By.id("checkout")).click();
	       

	        // Enter user info
	        driver.findElement(By.id("first-name")).sendKeys("Harini");
	        driver.findElement(By.id("last-name")).sendKeys("Test");
	        driver.findElement(By.id("postal-code")).sendKeys("500001");
	        Thread.sleep(1000);

	       // Continue and finish
	        driver.findElement(By.id("continue")).click();
	        

	        driver.findElement(By.id("finish")).click();
	        TakesScreenshot TS = (TakesScreenshot)driver;
			File sourcefile = TS.getScreenshotAs(OutputType.FILE);
			File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Swaglabs.png");
			sourcefile.renameTo(Targetfile);
			//driver.close();
	        

	        System.out.println("Order placed successfully!");

	        
	        //driver.quit();
	    }
		     
	     
	     

	}


