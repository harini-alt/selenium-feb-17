package Day2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicit_wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.quit();
        
	}

}
