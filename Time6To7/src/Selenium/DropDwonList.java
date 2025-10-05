package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDwonList {

	public static void main(String[] args) {
		
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.eroomrent.in/");
		WebElement ele=driver.findElement(By.id("location"));
		   Select se=new Select(ele);
		   
		   
		   List<WebElement> DropdownList=se.getOptions();
		   for(WebElement e1:DropdownList)
		   {
			  System.out.println(e1.getText()); 
			  
		   }
		 System.out.println("Total list="+ DropdownList.size());  
		 
	}

}
