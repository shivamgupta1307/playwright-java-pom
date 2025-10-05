package DataTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class KeyWordTesting {
public static WebDriver driver;

	public static void main(String[] args) {
		
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		
		
		KeyWordTesting.myAccount();
		 KeyWordTesting.loginbtn();
		 KeyWordTesting.enterEmail("shivamgupta1307@gmail.com");
		 KeyWordTesting.enterpassword("shivam@987");
		 KeyWordTesting.loginpage();
	    
	}
	
	
	public static void myAccount()
	{
	WebElement ele=	driver.findElement(By.partialLinkText("My Account"));
	ele.click();
	}
	
	public static void loginbtn()
	{
		WebElement ele1=driver.findElement(By.partialLinkText("Login"));
		ele1.click();
	}
	
	public static void enterEmail(String email)
	{
		WebElement ele2=driver.findElement(By.id("input-email"));
	    ele2.sendKeys(email);
	}
	
	public static void enterpassword(String password)
	{
		WebElement ele3=driver.findElement(By.id("input-password"));
		ele3.sendKeys(password);
	}
	public static void loginpage()
	{
		WebElement ele4=driver.findElement(By.cssSelector("input[value='Login']"));
		ele4.click();
	}
	
	
	

}
