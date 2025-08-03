package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
        driver = new EdgeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        WebElement desk = driver.findElement(By.xpath("//input[@value='Search']"));
        Actions act = new Actions(driver);
      act.moveToElement(desk).perform();
      act.contextClick(desk).perform();
      desk.click();
      //  driver.quit();
        

	}

}
