package TestNGClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DataProvider2 {
	public static WebDriver driver;
	SoftAssert softassert=new SoftAssert();
	@Test(dataProvider="getdata")
	public void dataprovider(String mail_id, String password)
	{
		System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		
		driver.findElement(By.name("txtEmail")).sendKeys(mail_id);
		driver.findElement(By.name("txtPassword")).sendKeys(password);
		driver.findElement(By.name("btnsubmit")).click();
softassert.assertTrue(driver.findElement(By.partialLinkText("Logout")).isDisplayed());
		 driver.quit();
		 softassert.assertAll();
}
	@DataProvider
  public static Object [][] getdata()
	{
		Object [][]data= {{"Wankhedeneha09@gmail.com","Neha@2000"},
				            {" barkhaprajapati.text@gmail.com","1234567"},
				            {"ajay333silky@gmail.com","Ajay@22396"}};
		
		return data;
		
	}

}
