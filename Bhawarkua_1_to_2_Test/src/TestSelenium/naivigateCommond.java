package TestSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class naivigateCommond {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
	WebElement header=driver.findElement(By.tagName("nav"));
	int a=header.findElements(By.tagName("a")).size();
	System.out.println("Total Headerlink="+a);
	
	WebElement Footer=driver.findElement(By.tagName("footer"));
	int b= Footer.findElements(By.tagName("a")).size();
	System.out.println("Total FooterLink= "+b);
	
	
	WebElement ele=driver.findElement(By.partialLinkText("FAQ"));
	ele.click();
     driver.navigate().back();
     driver.navigate().refresh();
     
	WebElement ele1=driver.findElement(By.partialLinkText("Contact Us"));
	ele1.click();
	driver.navigate().back();
    driver.navigate().refresh();
    
	WebElement ele2=driver.findElement(By.partialLinkText("About Us"));
	ele2.click();
	driver.navigate().back();
    driver.navigate().refresh();
    
    driver.navigate().to("https://www.shivatutorials.com/");
	
	
	
	
	

	}

}
