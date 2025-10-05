package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
	String Tooltip=driver.findElement(By.xpath("//div[@id=\"pageFooterChildren\"]/ul/li[1]/a")).getAttribute("title");
			
			
			
	String title="Sign up for Facebook";
	if(Tooltip.equals(title))
	{
		System.out.println("TestPass"+title);
	}
	else
	{
		System.out.println("TestFail");
	}
		
		//driver.close();
		

	}

}
