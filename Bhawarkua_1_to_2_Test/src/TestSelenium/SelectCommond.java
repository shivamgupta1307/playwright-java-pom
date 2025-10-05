package TestSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

public class SelectCommond {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys("miny1234@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("Ram@123");
		driver.findElement(By.name("btnsubmit")).click();
		
	WebElement ele=	driver.findElement(By.partialLinkText("Add Room"));
	ele.click();
		
	WebElement Ele2=driver.findElement(By.id("ddllocation"));
		Select se=new Select(Ele2);
		//se.selectByVisibleText("Bhawarkua Bholaram Gate");
		//se.selectByIndex(5);
           se.selectByValue("6");
           
           
       driver.findElement(By.name("file")).sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");
           
           
	}

}
