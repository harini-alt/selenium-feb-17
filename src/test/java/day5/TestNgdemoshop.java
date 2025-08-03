package day5;

public class TestNgdemoshop {
	
	WebDriver driver;
	
	@BeforeSuite
	
	public void beforeSuite()
	{
	
	System.out.println("Starting the test suite");
	

}
@BeforeTest
	
	public void beforeTest()
	{
	
	System.out.println("opening the browser to test");
	
	}
@BeforeClass

public void setUpClass()
{

driver = new ChromeDriver;
driver.manage().window().maximize();


}
@BeforeMethod

public void loginTest()
{

	 driver.get("https://demowebshop.tricentis.com/login");
	 System.out.println("Navigated to demowebshop");
	 
	 
	// cookies
     Set<Cookie> cookies = driver.manage().getCookies();
     System.out.println("Cookies before test: " + cookies.size());
     for (Cookie cookie : cookies) {
         System.out.println(cookie.getName() + " => " + cookie.getValue());
     }

     //  custom cookie
     Cookie myCookie = new Cookie("testCookie", "12345");
     driver.manage().addCookie(myCookie);
     System.out.println("Added testCookie");
 }
	    


}
@Test(priority=1)
public void loginTest()
{
	driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("21062003");
	driver.findElement(By.name("RememberMe")).click();
    driver.findElement(By.linkText("Log.in")).click();
     
WebElement account = driver.findElement(By.className("account"));


Assert.assertTrue(account.isDisplayed(), "Login was not successful");
System.out.println("Login test passed");
}

@AfterMethod
public void afterMethod() 
{
System.out.println("Test method completed");
}

@AfterClass
public void tearDown()
{
if (driver != null) {
    driver.quit();
}
System.out.println("Closed the browser");
}

@AfterTest
public void afterTest() 
{
System.out.println("Test execution finished");
}

@AfterSuite
public void afterSuite() 
{
System.out.println("Test suite execution complete");
}
}
}







