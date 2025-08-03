package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Thirdamazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new FirefoxDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.amazon.in/ap/signin");
	     driver.findElement(By.xpath("//form[@name='signIn']")).click();

	     
	    
		 driver.quit();
		     

	     


	}

}
