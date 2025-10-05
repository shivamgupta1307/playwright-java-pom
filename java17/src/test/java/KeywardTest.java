import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeywardTest {
 public static WebDriver driver;
	public static void main(String[] args) {
		
		 driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.eroomrent.in/ownerlogin.php");

		 
		 KeywardTest.Enteremail("vanshkunhare10@gmail.com");
		 KeywardTest.Enterpassword("vanshk10");
		 KeywardTest.ClickButton();
		 KeywardTest.LogoutPage();
	     driver.quit();	 
	}

	
	public static void Enteremail(String Email)
	{
		WebElement email=driver.findElement(By.name("txtEmail"));
		email.sendKeys(Email);
	}
	
	public static void Enterpassword(String Password)
	{
		WebElement password=driver.findElement(By.name("txtPassword"));
		password.sendKeys(Password);
	}
	
	public static void ClickButton()
	{
		WebElement click=driver.findElement(By.name("btnsubmit"));
		click.click();
	}
	
	public static void LogoutPage()
	{
		WebElement logout=driver.findElement(By.partialLinkText("Logout"));
		String button=logout.getText();
		
		if(button.contains(button))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
	
}
