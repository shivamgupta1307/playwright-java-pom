package TestNG_FramWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PrectiSide_Class {

       	@Test(dataProvider = "getdata")
	    public void maxData(String email, String password) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.findElement(By.partialLinkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();

		driver.findElement(By.id("input-email")).sendKeys(email);

		driver.findElement(By.id("input-password")).sendKeys(password);

		driver.findElement(By.cssSelector("input[value='Login']")).click();

	}

	@DataProvider
	public Object getdata() {
		Object data[][] = { { "somugupta1307@gmail.com", "Somu@$789" },
				{ "somugupta1307@gmail.com", "Somu@$789" },
				{ "somugupta1307@gmail.com", "Somu@$789" }, 
				{ "somugupta1307@gmail.com", "Somu@$789" } };

		return data;

	}

}
