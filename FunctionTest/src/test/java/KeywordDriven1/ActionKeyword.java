package KeywordDriven1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v125.css.model.SelectorList;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ActionKeyword {
	public static WebDriver driver;
	
	public static void openBrowser()
	{
		driver=new ChromeDriver();
	}
	
	public static void navigate()
	{
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("http://www.automationpractice.pl/index.php");
	}
	
	
	public static void clickSighin()
	{
		WebElement sighin=driver.findElement(By.partialLinkText("Sign in"));
		sighin.click();
	}
	
	public static void inputUsername()
	{
		
		WebElement userName=driver.findElement(By.id("email"));
		userName.sendKeys("manish124@gmail.com");
		
	
	}
	public static void inputPass()
	{
		WebElement passwd=driver.findElement(By.id("passwd"));
		passwd.sendKeys("manish@987");
	}
	public static void clickNext()
	{
		driver.findElement(By.id("SubmitLogin")).click();
	}
	
	public static void clickLogOut()
	{
		driver.findElement(By.partialLinkText("Sign out")).click();
	}

}
