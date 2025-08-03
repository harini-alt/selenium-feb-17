package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Getmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new EdgeDriver();
	     driver.get("https://demowebshop.tricentis.com/login");
	     System.out.println(driver.getCurrentUrl());
	     System.out.println(driver.getTitle());
	     System.out.println(driver.getPageSource());
	     
	     driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("21062003");
	     driver.findElement(By.linkText("Log.in")).click();

	}

}
