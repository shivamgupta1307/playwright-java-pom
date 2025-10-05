package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_Class {

	public static void main(String[] args) {
		
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testing.eroomrent.in/");
	
		
		driver.findElement(By.partialLinkText("FAQ")).click();
		driver.findElement(By.partialLinkText("Contact Us")).click();
		
		Actions act=new Actions(driver);
		WebElement ele=driver.findElement(By.partialLinkText("Owner-G"));
		act.moveToElement(ele).build().perform();
		
		Actions click=new Actions(driver);
	WebElement Loginbtn =driver.findElement(By.partialLinkText("Login Here"));
		
		click.click(Loginbtn).perform();
		
		driver.findElement(By.name("txtEmail")).sendKeys("kharepriyanka74@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("admin123");
		driver.findElement(By.name("btnsubmit")).click();
		
		String link=driver.getCurrentUrl();
		System.out.println(link);
		
		String A="https://testing.eroomrent.in/owner/dashboard.php";
		
		
		if(link.equals(A))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
		driver.findElement(By.linkText("View Room")).click();
		
		
		/*
		Actions act2=new Actions(driver);
		
		WebElement ele2=driver.findElement(By.partialLinkText("Broker-G"));
		act2.moveToElement(ele2).perform();
		
		
		Actions act3=new Actions(driver);
		
		WebElement ele3=driver.findElement(By.partialLinkText("Rent"));
		act3.moveToElement(ele3).perform();
		
		*/
		

	}

}
