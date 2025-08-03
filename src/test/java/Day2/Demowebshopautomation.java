package Day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Demowebshopautomation {

    public static void main(String[] args) {
        
        WebDriver driver = new EdgeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();

        
        driver.findElement(By.linkText("Register")).click();

      
        driver.findElement(By.id("gender-female")).click();

        
        driver.findElement(By.id("FirstName")).sendKeys("Harini");

        
        driver.findElement(By.id("LastName")).sendKeys("Tester");

       
        driver.findElement(By.id("Email")).sendKeys("harini.test123@gmail.com");

       
        driver.findElement(By.id("Password")).sendKeys("Test@123");

        
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@123");

       
        driver.findElement(By.id("register-button")).click();

        // Optional: verify registration success
        WebElement resultMsg = driver.findElement(By.className("result"));
        if(resultMsg.getText().contains("Your registration completed"));
        {
            System.out.println("Registration successful!");
        } 

        // Close browser
        driver.quit();
    }
}