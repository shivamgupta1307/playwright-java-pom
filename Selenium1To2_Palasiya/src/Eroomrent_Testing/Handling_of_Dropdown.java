package Eroomrent_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_of_Dropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/ownerlogin.php");

		driver.findElement(By.name("txtEmail")).sendKeys("chaudadeeksha@gmail.com");
		driver.findElement(By.name("txtPassword")).sendKeys("dc14116209");
		driver.findElement(By.name("btnsubmit")).click();

		WebElement button = driver.findElement(By.partialLinkText("Add Room"));
		button.click();

		WebElement ele = driver.findElement(By.name("ddllocation"));
		Thread.sleep(2000);
		Select dropdown = new Select(ele);
		dropdown.selectByVisibleText("Old Palasia");

		WebElement ele4 = driver.findElement(By.name("ddllocation"));
		Select seleDrop = new Select(ele4);

		List<WebElement> ele5 = seleDrop.getOptions();
		System.out.println(ele5.size());
		
		for (WebElement e1 : ele5) {
			System.out.println(e1.getText());
		}

		WebElement ele1 = driver.findElement(By.name("ddlcat"));
		Select drop = new Select(ele1);
		drop.selectByIndex(1);
		Thread.sleep(3000);

		WebElement ele2 = driver.findElement(By.id("subcat"));

		Select drop1 = new Select(ele2);
		drop1.selectByValue("1");

		driver.findElement(By.name("txtdesc")).sendKeys("Java is best program");

		WebElement ele3 = driver.findElement(By.name("file"));
		ele3.sendKeys("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\testing image\\shivalogo.jpg");

	}

}
