package NormalJava;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Title {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.eroomrent.in/");
		
	
		
		String title=driver.getTitle();
		System.out.println("Title="+title);
		
		
		if(title!=" ")
		{
			System.out.println("Title is set=");
			System.out.println(title);
		}
		else
		{
			System.out.println("Title is not set");
		}

	

	WebElement ele=driver.findElement(By.partialLinkText("About Us"));
	    Actions act=new Actions(driver);
	    act.click(ele).perform();
	    WebElement ele1=driver.findElement(By.partialLinkText("Owner-G"));
	    Actions act1=new Actions(driver);
	    act1.moveToElement(ele1).build().perform();
	    
	    
	
	}
}
