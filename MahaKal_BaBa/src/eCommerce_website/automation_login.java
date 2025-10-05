package eCommerce_website;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.*;

public class automation_login {
	
	
	WebDriver driver;

    @BeforeClass
    public void setUp() {
       
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");  
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
    }

    @Test(priority=1)
    public void testLogin() throws InterruptedException {
     
           Actions act2 = new Actions(driver);
		WebElement signInAc = driver.findElement(By.id("nav-link-accountList"));
		act2.moveToElement(signInAc).perform();
		Thread.sleep(2000);
		act2.click(signInAc).build().perform();
		
		driver.findElement(By.partialLinkText("Sign in")).click();
        
		Thread.sleep(2000);
        //Find and fill in the login form
		
        WebElement username= driver.findElement(By.id("userid"));
        username.sendKeys("your_id/emailid");
        driver.findElement(By.id("continue")).click();
        
        
        WebElement password= driver.findElement(By.id("ap_password"));  
        password.sendKeys("your_password");
        
        WebElement loginbuttion= driver.findElement(By.id("signInSubmit")); 
        loginbuttion.click();
    }
   
    @Test(priority=2)
    public void productsearch() throws InterruptedException
    {
        // Perform product search
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));  
        searchBox.sendKeys("Smartphone");
      
        WebElement clickoption = driver.findElement(By.id("nav-search-submit-button")); 
        clickoption.click();
        
        String pageTitle = driver.getTitle();
        System.out.println("Title"+pageTitle);
       Assert.assertTrue(pageTitle.contains("Smartphone"));
        Assert.assertTrue(driver.getPageSource().contains("Smartphone"));
       
        WebElement productNameElement = driver.findElement(By.cssSelector("div[data-avar='desc']"));
        productNameElement.click();
        String productName = productNameElement.getText();
       System.out.println("Product Name: " + productName);
       
      WebElement productPriceElement = driver.findElement(By.cssSelector("span[data-a-size='xl']"));  
        String productPrice = productPriceElement.getText();
       System.out.println("Product Price: " + productPrice);
   
    
      
       
    
    }
        
    

    @AfterClass
    public void tearDown() {
       
       // driver.quit();
    }

}
