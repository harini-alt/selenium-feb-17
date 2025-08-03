package Day2;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dropdownex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		    try {
		        WebDriver driver;
		        driver = new EdgeDriver();
		        driver.get("https://www.facebook.com/r.php?entry_point=login");
		        driver.manage().window().maximize();

		        
		        driver.findElement(By.name("firstname")).sendKeys("Harini");
		        driver.findElement(By.name("lastname")).sendKeys("Tester");
		        
		    
		        driver.findElement(By.name("reg_email__")).sendKeys("abc@gmail.com");
		        
		    
		        driver.findElement(By.name("reg_passwd__")).sendKeys("78888777");

		    
		        Select dropcount = new Select(driver.findElement(By.id("day")));
		        dropcount.selectByIndex(15);
		        Select dropcount1 = new Select(driver.findElement(By.id("month")));
		        dropcount1.selectByValue("6");
		        Select dropcount2 = new Select(driver.findElement(By.id("year")));
		        dropcount2.selectByVisibleText("2003");

		    
		        
		        driver.findElement(By.xpath("//input[@value='1']")).click();
		        JavascriptExecutor js = (JavascriptExecutor)driver;
		        //by using pixel
		       // js.executeScript("window.scrollBy(0,350)","");
		      js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		        
		        //by element
		       
		              
		                WebElement SignupTab = driver.findElement(By.name("websubmit"));

		                // Scroll to the tab
		                
		                js.executeScript("arguments[0].scrollIntoView();", SignupTab);

		                // Click the tab
		                SignupTab.click();
		              //  WebElement desk = driver.findElement(By.xpath("//input[@value='Search']"));
		                Actions act = new Actions(driver);
		              //  act.moveToElement(desk).perform();
		                //for screenshot
		        		TakesScreenshot TS = (TakesScreenshot)driver;
		        		File sourcefile = TS.getScreenshotAs(OutputType.FILE);
		        		File Targetfile = new File(System.getProperty("user.dir")+"//Screenshot\\Excelr2.png");
		        		sourcefile.renameTo(Targetfile);
		        		//driver.close();
		        		

		              //for cookies
		        		System.out.println(driver.manage().getCookies());
		        		Cookie C1 = new Cookie("SeleniumTesting","Java");
		        		driver.manage().addCookie(C1);
		        		System.out.println(driver.manage().getCookies());
		        		driver.manage().deleteAllCookies();
		        		
		        		
		        		//implicit wait
		        		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        		 
		        		 //explicit wait
		        		// WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		        	      //  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("small-searchterms")));
		        	        
		        		driver.quit();
		                


		    } 
		    catch (Exception e)
		    {
		        e.printStackTrace();
		    }
		    finally
		    {
	}
}
}
		
		
		                   