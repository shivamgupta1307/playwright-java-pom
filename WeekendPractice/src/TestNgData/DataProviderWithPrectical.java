package TestNgData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

    public class DataProviderWithPrectical {
    public static WebDriver driver;
    public static SoftAssert softassert=new SoftAssert();
    
    @Test(dataProvider="getData")
   
    public void ninjaLoginTest(String username,String password) throws InterruptedException
    {
    	System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
       driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://tutorialsninja.com/demo/");
       driver.findElement(By.linkText("My Account")).click();
       Thread.sleep(2000);
       driver.findElement(By.linkText("Login")).click();
       Thread.sleep(2000);
       driver.findElement(By.id("input-email")).sendKeys(username);
       Thread.sleep(2000);
       driver.findElement(By.id("input-password")).sendKeys(password);
       Thread.sleep(2000);
       driver.findElement(By.cssSelector("input.btn.btn-primary")).click();
       softassert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
       softassert.assertAll();
       
       driver.quit();
       
       
    }
	
    @DataProvider
    public Object[][] getData()
    {
    	Object[][] data= {{"seleniumpanda@gmail.com","Selenium@123"},
    			          {"seleniumpanda1@gmail.com","Selenium@123"},
    			          {"seleniumpanda2@gmail.com","Selenium@123"},
    			          {"seleniumpanda3@gmail.com","Selenium@123"}};
    	
    	
		return data;
    	
    }
	
	
	
}
