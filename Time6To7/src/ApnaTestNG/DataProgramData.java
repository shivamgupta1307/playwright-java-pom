package ApnaTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class DataProgramData {
	
	
	@Test(dataProvider="getData")
	public void EroomRent(String email,String pass)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");
		driver.findElement(By.name("txtEmail")).sendKeys(email);
		driver.findElement(By.name("txtPassword")).sendKeys(pass);
		driver.findElement(By.name("btnsubmit")).click();
		driver.quit();
		
	}
	
	
	@DataProvider
	public Object getData()
	{
		Object data[][]= {{"gaganpreetkaur190994@gmail.com","AGAMSINGH"},
				          {"Wankhedeneha09@gmail.com","Neha@2000"},
				          {"ajay333silky@gmail.com","Ajay@22396"}};
		
		
		
		return data;
		
	}

}
