package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Scrollview {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
        driver = new EdgeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        //by using pixel
       // js.executeScript("window.scrollBy(0,350)","");
      js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        
        //by element
       
                // Locate the "Electronics" tab
                WebElement electronicsTab = driver.findElement(By.linkText("Electronics"));

                // Scroll to the tab
                
                js.executeScript("arguments[0].scrollIntoView();", electronicsTab);

                // Click the tab
                electronicsTab.click();
                driver.quit();
            
        
		       
        


	}

}
