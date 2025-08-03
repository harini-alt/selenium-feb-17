package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class NaukriAutomate {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1: Open Naukri login page
            driver.get("https://www.naukri.com/nlogin/login");

           
            // Step 2: Login
            driver.findElement(By.cssSelector("input#usernameField")).sendKeys("Navadish167@gmail.com");
            driver.findElement(By.cssSelector("input#passwordField")).sendKeys("123456");
            driver.findElement(By.cssSelector("button[type='submit']")).click();

            // Step 3: Wait for profile page link and click
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement profileLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href*='mnjuser/profile']")));
            profileLink.click();
            
            
          WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@type='file']")));

            
            // Step 5: Upload the resume file
            String filePath = "C:\\Users\\harin\\eclipse-workspace\\Feb_17th_selenium\\Files\\Harini Resume.pdf";
            fileInput.sendKeys(filePath);

            System.out.println("Resume uploaded successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // driver.quit(); 
        }
    }
}		