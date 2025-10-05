package SoftwareTest_Class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class First_Class_ {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://testing.eroomrent.in/");
		
		
		
		
		
		String URL=driver.getCurrentUrl();
		System.out.println("Url="+URL);
		
		String s="https://testing.eroomrent.in/";
		
		if(URL.equals(s))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
		
		
		String Title=driver.getTitle();
		System.out.println("TiTle="+Title);
		
	//	String Page=driver.getPageSource();
	//	System.out.println("PageSource="+Page);
		
	List<WebElement> Totallink=driver.findElements(By.tagName("a"));
		
		System.out.println("TotalLinks="+Totallink.size());
		
		for(WebElement x:Totallink )
		{
			System.out.println(x.getAttribute("href"));
		}
		
		WebElement ele=driver.findElement(By.tagName("nav"));
	int a=ele.findElements(By.tagName("a")).size();
	System.out.println("TotalLink="+a);
		
		
		
		//driver.close();

	}

}
