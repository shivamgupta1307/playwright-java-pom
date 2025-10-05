package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWebTebal {

	public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	String Table=driver.findElement(By.xpath("//table[@name=\"BookTable\"]/tbody/tr[2]/td[2]")).getText();         System.out.println(Table);
      List<WebElement> RowList= driver.findElements(By.xpath("//table[@name=\"BookTable\"]/tbody/tr"));
        System.out.println("Total RowList="+RowList.size());
       
     List<WebElement> ColumnList= driver.findElements(By.xpath("//table[@name=\"BookTable\"]/tbody/tr/th"));
        System.out.println("Total ColumnList="+ColumnList.size());
        
        for(int r=2;r<=RowList.size();r++)
        {
        	for(int c=1;c<=ColumnList.size();c++)
        	{
String TotalTable=driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr[" + r + "]/td[" + c + " ]")).getText();
        		
        		System.out.println(TotalTable);
        		
        	}
        }
	}

}
