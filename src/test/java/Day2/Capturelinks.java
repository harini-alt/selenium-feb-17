package Day2;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Capturelinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	    List<WebElement>totallinks =  driver.findElements(By.tagName("a"));
	    System.out.println("Total number of links"+totallinks.size());
	    TakesScreenshot TS = (TakesScreenshot)driver;
		File sourcefile = TS.getScreenshotAs(OutputType.FILE);
		File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Excelr1.png");
		sourcefile.renameTo(Targetfile);
	    driver.close();
	    
	    

	}

}
