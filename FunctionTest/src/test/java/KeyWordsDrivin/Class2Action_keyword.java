package KeyWordsDrivin;

import java.time.Duration;

import org.apache.logging.log4j.core.util.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class2Action_keyword {
	
	
	public static WebDriver driver;

	public void openBrowser()

	{

	System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");

//	FirefoxOptions options = new FirefoxOptions();

	 driver = new ChromeDriver();

	

	}

	public void navigate()

	{

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	driver.get(Class1Constants.URL );

	}

	public void clickSignIn_h()

	{

	driver.findElement(By.xpath("//a[@id='signin']")).click();

	}

	public void enterEmail()

	{

	driver.findElement(By.xpath("//div[@id='username']/div/div[1]/div[1]")).sendKeys(Class1Constants.username);

	}

	public void enterPassword()

	{

	driver.findElement(By.xpath("//div[@class=' css-1wa3eu0-placeholder'])[2]")).sendKeys(Class1Constants.password);

	}

	public void clickSignIn()

	{

	driver.findElement(By.xpath("//button[@id='login-btn']")).click();

	}

	public void verifyUserName()

	{

	String username =new String ("your_username");

	username.equals(driver.findElement(By.xpath("//span[@class='username']")));

	}

	public void logout()

	{

	driver.findElement(By.xpath("//a[@id='logout']")).click();

	}

	public void verifySignBtn()

	{

	String signIn =new String ("Sign In");

	signIn.equals(driver.findElement(By.xpath("//a[@id='signin']")));

	}

	public void closeBrowser()

	{

	driver.quit();
	}

}
