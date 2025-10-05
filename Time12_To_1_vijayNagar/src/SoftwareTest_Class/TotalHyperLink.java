package SoftwareTest_Class;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalHyperLink {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		int a=0,b=0;
		
		List <WebElement> totalLink=driver.findElements(By.tagName("a"));
		Iterator it=totalLink .iterator();
		
		ArrayList arrlist=new ArrayList();
		
		for(int i=0;i<totalLink.size();i++)
		{
			WebElement e=(WebElement)totalLink.get(i);
			String u=e.getAttribute("href");
			if(u.equals("")|| u.equals("#"))
			{
				a++;
			}
			else {
				b++;
			}
		arrlist.add(u);
		System.out.println(u);
		}
		
		for(Object o:arrlist)
		{
			driver.navigate().to(o.toString());
			driver.navigate().back();
			driver.navigate().refresh();
		}
		
		System.out.println("TotalHyperLink= " +totalLink.size());
		System.out.println("TotalWorkingLink= "+b);
		System.out.println("TatalNotWorkingLink= "+a);
		
	}

}
