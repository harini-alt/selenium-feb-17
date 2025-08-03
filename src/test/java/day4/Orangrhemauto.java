package day4;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Orangrhemauto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver;
        driver = new EdgeDriver();
        
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
try
{
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
       //Alert myalert = driver.switchTo().alert();
	    // myalert.accept();
	     
	                 Thread.sleep(4000);

	                
	                 driver.findElement(By.xpath("//span[text()='My Info']")).click();
	                 Thread.sleep(3000);

	                
	                 WebElement firstName = driver.findElement(By.name("firstName"));
	                 firstName.clear();
	                 firstName.sendKeys("Harini");

	                 WebElement lastName = driver.findElement(By.name("lastName"));
	                 lastName.clear();
	                 lastName.sendKeys("R");

	                 Thread.sleep(1000);
	                 driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
	                 Thread.sleep(2000);

	                 
	                 driver.findElement(By.xpath("//a[text()='Contact Details']")).click();
	                 Thread.sleep(3000);

	                 // Fill Address details
	              // Fill contact details
	                 driver.findElements(By.cssSelector(".oxd-input.oxd-input--focus")).get(0).sendKeys("123 Street");
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(1).sendKeys("Apt 5B");
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(2).sendKeys("Hyderabad");
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(3).sendKeys("Telangana");
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(4).sendKeys("505301");

	                 // Country selection
	                 driver.findElement(By.xpath("//div[@class='oxd-select-text-input']")).click();
	                 Thread.sleep(1000);
	                 driver.findElement(By.xpath("//span[text()='India']")).click();

	                 // Phone numbers
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(5).sendKeys("0401234567"); // Home
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(6).sendKeys("9876543210"); // Mobile
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(7).sendKeys("0407654321"); // Work

	                 // Email
	                 driver.findElements(By.cssSelector("input[class$='oxd-input']")).get(8).sendKeys("harini@example.com"); // Work email

	                 // Save
	                 driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
	                 
	                 System.out.println("Info done Successfully");
	                 } catch (Exception e) {
	                 e.printStackTrace();
	             } finally {
	                 
	             }
	         }
	     }	    