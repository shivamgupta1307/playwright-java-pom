package DataProviderClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SeleniumCodeData {
	public static WebDriver driver;
	public SoftAssert softassert=new SoftAssert();
	@Test(dataProvider="getdata")
	public void datapro(String name,String password)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys(name);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		
		driver.findElement(By.name("btnsubmit")).click();
		softassert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		softassert.assertAll();
		driver.quit();
		
		
	}
	
	@DataProvider
	public Object[][]getdata()
	{
		Object [][]data= {{"nitinjatav@gmail.com","12345678"},
				           {"gaganpreetkaur190994@gmail.com","AGAMSINGH"}};
		return data;
		
	}

}
