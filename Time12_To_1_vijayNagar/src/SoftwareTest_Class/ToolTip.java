package SoftwareTest_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		String ActualToltip=driver.findElement(By.partialLinkText("Sign Up"))
				.getAttribute("title");
		System.out.println(ActualToltip);
		
		//String to="Sign up for Facebook";
		if(ActualToltip.equals("Sign up for Facebook"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
		
		String title=driver.findElement(By.className("_8eso")).getText();
		System.out.println(title); 
		if(title.equals("Facebook helps you connect and share with the people in your life."))
		{
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		String btn=driver.findElement(By.xpath
			("//div[@role='contentinfo']/ul/li[30]/a")).getAttribute("title");
     System.out.println(btn);
		String data="Visit our contact uploading and non-users notice.";
		      
		if(btn.equals(data))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
		
	}

}
