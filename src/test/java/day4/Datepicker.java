package day4;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Datepicker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver  driver;
	     driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id=\"datepicker\"]")).sendKeys("12/04/2025");
		
	}

}
