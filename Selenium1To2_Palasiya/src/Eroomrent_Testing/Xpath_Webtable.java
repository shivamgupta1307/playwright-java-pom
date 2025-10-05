package Eroomrent_Testing;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Webtable {
	
	public static void main(String args[])
	{
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
driver.get("file:///C:/Users/shivam%20gupta/OneDrive/Desktop/Prectic.html");
WebElement ele = driver.findElement(By.xpath("/html/body/table/tbody/tr[2]/td[1]"));
	System.out.println(ele.getText());

	List<WebElement> TotalRow=driver.findElements(By.xpath("/html/body/table/tbody/tr"));
	System.out.println("TotalRow= "+TotalRow.size());
	

	List<WebElement> Totalcell=driver.findElements(By.xpath("/html/body/table/tbody/tr/th"));
	System.out.println("TotalCell= "+Totalcell.size());
	
	for(int r=2 ;r<=TotalRow.size();r++)
	{
		for(int c=1 ;c<=Totalcell.size();c++)
		{
		String Row_col = driver.findElement(By.xpath("/html/body/table/tbody/tr["+ r +"]/td["+ c +"]")).getText();
			System.out.println(Row_col);
		}
		
	}
	
	}

}
