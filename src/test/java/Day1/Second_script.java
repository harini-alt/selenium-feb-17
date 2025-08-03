package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Second_script {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new FirefoxDriver();
	     driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");;
	     driver = new FirefoxDriver();
	     driver.manage().window().maximize();");
	    
         driver.findElement(By.name("Email")).sendKeys("abc@gmail.com");
		 driver.findElement(By.name("Password")).sendKeys("Password");
		 driver.findElement(By.name("RememberMe")).click();
		// driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[4]/div[2]/div/div[2]/div[1]/div[2]/div[2]/form/div[5]/input")).click();
		 driver.findElement(By.xpath("//input[@class=\"button-1 login-button\"]")).click();
	     Thread.sleep(5000);
		 driver.quit();
		     


	}

}
