package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Alerts_PopupHandling {



	public static  void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new FirefoxDriver();
	     driver.manage().window().maximize();
	     driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	     //1st approach
	     driver.findElement(By.xpath("/html/body/div[2]/div/div/ul/li[1]/button")).click();
	    Alerts myalert = driver.switchTo().alert();
	     myalert.accept();
	}

}
