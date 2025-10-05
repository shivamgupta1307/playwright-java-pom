package Jai_Ho_BaBa;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class https_www_amazon_in {
	public static WebDriver driver;

	@BeforeTest
	public void amazon()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
	
		
		String Title = driver.getTitle();
		System.out.println("Title=" + Title);

		String Url = driver.getCurrentUrl();
		System.out.println("URL= " + Url);

		List<WebElement> TotalLink = driver.findElements(By.tagName("a"));
		System.out.println("TotalLinks= " + TotalLink.size());

		// will we check UperHeader Section Links

		WebElement HeaherLink = driver.findElement(By.cssSelector("header[id=\"navbar-main\"]"));
		int a = HeaherLink.findElements(By.tagName("a")).size();
		System.out.println("Total HeaherLink= " + a);

		WebElement FooterLink = driver.findElement(By.cssSelector("div[id=\"navFooter\"]"));
		int b = FooterLink.findElements(By.tagName("a")).size();
		System.out.println("Total FooterLink= " + b);
	}
		// Headersection menuiteam
/*
	@Test(priority =1)
	public void headersection() throws InterruptedException
	{
		WebElement logo = driver.findElement(By.id("nav-logo-sprites"));
		logo.click();

		WebElement location = driver.findElement(By.id("glow-ingress-block"));
		location.click();
		driver.navigate().back();

		Actions act = new Actions(driver);
		WebElement sarchbarAllButtion = driver.findElement(By.className("nav-search-facade"));
		act.click(sarchbarAllButtion).build().perform();
		driver.navigate().refresh();

		WebElement Sarchbar = driver.findElement(By.cssSelector("input[id='twotabsearchtextbox']"));
		Sarchbar.sendKeys("paint");

		driver.findElement(By.id("nav-search-submit-text")).click();
		driver.navigate().back();

		Actions act1 = new Actions(driver);
		WebElement contryNameDrobdwonlist = driver.findElement(By.className("icp-nav-link-inner"));
		act1.moveToElement(contryNameDrobdwonlist).build().perform();
		act1.click(contryNameDrobdwonlist).build().perform();
		driver.navigate().back();

		Actions act2 = new Actions(driver);
		WebElement signInAc = driver.findElement(By.id("nav-link-accountList"));
		act2.moveToElement(signInAc).perform();
		Thread.sleep(2000);
		act2.click(signInAc).build().perform();
		Thread.sleep(2000);
		driver.navigate().back();

		WebElement ReturnsButtion = driver.findElement(By.id("nav-orders"));
		ReturnsButtion.click();
		driver.navigate().back();

		WebElement cartButtion = driver.findElement(By.id("nav-cart"));
		cartButtion.click();
		driver.navigate().back();

		// Lower Headersection

		WebElement Allhamburger_menu = driver.findElement(By.id("nav-hamburger-menu"));
		Allhamburger_menu.click();
      driver.navigate().refresh();
      
      
      WebElement AmazonminiTV=driver.findElement(By.partialLinkText("Amazon miniTV"));
      AmazonminiTV.click();
      driver.navigate().back();
      
      WebElement Sell=driver.findElement(By.partialLinkText("Sell"));
      Sell.click();
      driver.navigate().back();
      
      WebElement BestSellers=driver.findElement(By.partialLinkText("Best Sellers"));
      BestSellers.click();
      driver.navigate().back();
      
      WebElement Mobiles=driver.findElement(By.partialLinkText("Mobiles"));
      Mobiles.click();
      driver.navigate().back();
      
      WebElement Today_sDeals=driver.findElement(By.partialLinkText("Today's Deals"));
      Today_sDeals.click();
      driver.navigate().back();
     
      Actions actions=new Actions(driver);
      WebElement Prime=driver.findElement(By.partialLinkText("Prime"));
      actions.moveToElement(Prime).perform();
      
      WebElement CustomerService=driver.findElement(By.partialLinkText("Customer Service"));
      CustomerService.click();
      driver.navigate().back();
      
      WebElement  Electronics=driver.findElement(By.partialLinkText("Electronics"));
      Electronics.click();
      driver.navigate().back();
      
      WebElement NewReleases=driver.findElement(By.partialLinkText("New Releases"));
      NewReleases.click();
      driver.navigate().back();
	} 
//      WebElement AmazonHome=driver.findElement(By.partialLinkText("Amazon Home"));
//      AmazonHome.click();
//  
     
 */
      //Footer Section
      @Test(priority =2)
      public void footer() throws InterruptedException
      {
    	  
      WebElement aboutus=driver.findElement(By.xpath("//div[@class='navFooterVerticalRow navAccessibility']/div[1]/ul[1]/li[1]"));
         aboutus.click();
     // driver.navigate().back();
      
      WebElement Career=driver.findElement(By.partialLinkText("Careers"));
      Career.click();
    driver.navigate().back();
    
    WebElement PressReleases=driver.findElement(By.partialLinkText("Press Releases"));
    PressReleases.click();
    driver.navigate().back();
    
    WebElement AmazonScience=driver.findElement(By.partialLinkText("Amazon Science"));
    AmazonScience.click();
    
    
    driver.navigate().back();
   
    Thread.sleep(2000);
   WebElement facebook=driver.findElement(By.xpath("Facebook"));
   facebook.click();
   driver.navigate().back();
   
  
   WebElement twitter=driver.findElement(By.partialLinkText("Twitter"));
   twitter .click();
   driver.navigate().back(); 
   
   
   WebElement instagram=driver.findElement(By.partialLinkText("Instagram"));
   instagram .click();
   
   driver.navigate().back();
    
    
      
      
      
      
}
      
      
      
      
      
     @AfterTest
     public void close()
     {
    	driver.quit(); 
     }
      
      
      
      
	

	}


