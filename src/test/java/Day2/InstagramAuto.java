package Day2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;




public class InstagramAuto {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver;
	        driver = new EdgeDriver();
	        
	        driver.get("https://www.instagram.com/accounts/emailsignup/");
	         driver.manage().window().maximize();

	        
 

	                // Fill the sign-up form
	                WebElement email = driver.findElement(By.name("emailOrPhone"));
	                email.sendKeys("harinil23@example.com");

	                WebElement fullName = driver.findElement(By.name("fullName"));
	                fullName.sendKeys("harini");

	                WebElement username = driver.findElement(By.name("username"));
	                username.sendKeys("hari12345");

	                WebElement password = driver.findElement(By.name("password"));
	                password.sendKeys("890000988");

	               

	                // Click the sign-up button
	                WebElement signUpButton = driver.findElement(By.xpath("//button[@type='submit']"));
	                signUpButton.click();
	                
	                System.out.println("Registration done Successfully");

	               
	                Thread.sleep(5000);
	                driver.quit();
	            }
	        }