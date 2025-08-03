package Day2;
import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Screenshotex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		
				WebDriver driver;
				driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://demowebshop.tricentis.com/");
				TakesScreenshot TS = (TakesScreenshot)driver;
				File sourcefile = TS.getScreenshotAs(OutputType.FILE);
				File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Excelr.png");
				sourcefile.renameTo(Targetfile);
				driver.close();
				
				

			}

		}

	


