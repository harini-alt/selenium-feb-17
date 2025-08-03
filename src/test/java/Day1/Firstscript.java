package Day1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Firstscript {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		// driver = new ChromeDriver();
		WebDriver  driver;
	     driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("21062003");
		TakesScreenshot TS = (TakesScreenshot)driver;
		File sourcefile = TS.getScreenshotAs(OutputType.FILE);
		File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Excelr1.png");
		sourcefile.renameTo(Targetfile);
		driver.close();
		
		Thread.sleep(5000);
		/*driver.quit();*/

	}

}

