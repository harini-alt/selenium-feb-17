package Day2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;



import java.util.List;


public class Amazonreg {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver  driver;
	     driver = new EdgeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.amazon.in/");
	     
	     
	     
	             // Search for Samsung mobile
	             driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("Samsung mobile");
	             driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
	             Thread.sleep(3000); // Let the search results load

	             // Filter: RAM - 4 to 5.9 GB
	             try {
	                 driver.findElement(By.cssSelector("#p_n_feature_thirty_browse-bin\\/44897296031 > span > a > div > label > i")).click();
	                 Thread.sleep(3000);
	             } catch (Exception e) {
	                 System.out.println("RAM filter not found");
	             }

	             // Filter: Storage - 128 GB
	             try {
	                 driver.findElement(By.cssSelector("#p_n_feature_twenty-nine_browse-bin\\/81332994031 > span > a > div > label > i")).click();
	                 Thread.sleep(3000);
	             } catch (Exception e) {
	                 System.out.println("Storage filter not found");
	             }

	             // Filter: 5G
	             try {
	                 driver.findElement(By.cssSelector("#p_n_feature_twenty-five_browse-bin\\/33962382031 > span > a > div > label")).click();
	                 Thread.sleep(3000);
	             } catch (Exception e) {
	                 System.out.println("5G filter not found");
	             }

	             // Click the first product
	             try {
	                 List<WebElement> products = driver.findElements(By.cssSelector("#d854fb6a-3e5c-4ea3-85a8-a318ff7aaa03 > div > div > span > div > div > div > div.puisg-col.puisg-col-0-of-4.puisg-col-0-of-8.puisg-col-4-of-12.puisg-col-8-of-16.puisg-col-12-of-20.puisg-col-12-of-24.puis-list-col-right > div > div > div.a-section.a-spacing-none.puis-padding-right-small.s-title-instructions-style > a > h2 > span"));
	                 if (!products.isEmpty()) {
	                     products.get(1).click();
	                 } else {
	                     System.out.println("No products found.");
	                     driver.quit();
	                     return;
	                 }
	             } catch (Exception e) {
	                 System.out.println("Error clicking product.");
	             }

	             // Switch to new tab
	             for (String tab : driver.getWindowHandles()) {
	                 driver.switchTo().window(tab);
	             }

	             Thread.sleep(3000); // Let product page load

	             // Add to cart
	             try {
	                 driver.findElement(By.cssSelector("#add-to-cart-button")).click();
	                 System.out.println("Added to cart successfully!");
	             } catch (Exception e) {
	                 System.out.println("Add to cart failed.");
	             }

	             // Close browser
	             driver.quit();
	         }
	     }	