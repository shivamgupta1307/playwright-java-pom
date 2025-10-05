package TestNgData;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class EroomTitle {
	
public static	WebDriver driver;
	@BeforeTest
	public void Loginpage()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();	
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	}

	@Test
	public void GetTitle()
	{
		String CurrentUrl=driver.getCurrentUrl();
		System.out.println(CurrentUrl);
		
		
	}
	
	@AfterTest
	public void LogoutPage()
	{
		
	}
	
}
