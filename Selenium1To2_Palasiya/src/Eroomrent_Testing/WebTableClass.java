package Eroomrent_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableClass {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
	WebElement ele=	driver.findElement(By.xpath("//table[@name=\"BookTable\"]/tbody/tr[2]/td[1]"));
		System.out.println(ele.getText());
		
		
	List<WebElement>TotalRow=driver.findElements
			(By.xpath("//table[@name=\"BookTable\"]/tbody/tr"));
	
	System.out.println("TotalRow= "+TotalRow.size());
	
	List<WebElement>TotalCell=driver.findElements
			(By.xpath("//table[@name=\"BookTable\"]/tbody/tr/th"));
	
	System.out.println("TotalRow= "+TotalCell.size());
	
	for(int row=2;row<=TotalRow.size();row++)
	{
		for(int cell=1;cell<TotalCell.size();cell++)
		{
			WebElement ele1=	driver.findElement
		(By.xpath("//table[@name=\"BookTable\"]/tbody/tr["+row+"]/td["+cell+"]"));
			System.out.println(ele1.getText());
		}
	}
	}

}
