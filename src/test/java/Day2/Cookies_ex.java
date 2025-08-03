package Day2;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies_ex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println(driver.manage().getCookies());
		Cookie C1 = new Cookie("SeleniumTesting","Java");
		driver.manage().addCookie(C1);
		System.out.println(driver.manage().getCookies());
		driver.manage().deleteAllCookies();
		driver.quit();
		
		


	}

}
