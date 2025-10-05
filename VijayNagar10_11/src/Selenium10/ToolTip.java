package Selenium10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		String Tooltip=driver.findElement(By.xpath("//div[@id='pageFooterChildren']/ul/li[1]/a")).getAttribute("title");
		
		String expected="Sign up for Facebook";
		if(Tooltip.equals(expected))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
        
	}

}
