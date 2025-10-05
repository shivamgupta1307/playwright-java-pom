package Nishi;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HyperlinkUrl {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
	    driver.get("https://www.shivaconceptsolution.com");
	//print url
	    String s= driver.getCurrentUrl();
	    
	    System.out.println(s);
	    //Total hyparlink
	    List<WebElement> linkElement = driver.findElements(By.tagName("a"));
	System.out.println("total link on webpage:"+linkElement.size());
	System.out.println(driver.getCurrentUrl());
	    
	    for (WebElement s2:linkElement)
	    {
	    	System.out.println(s2.getText());
	    }
	    //Total image
	    WebElement image =driver.findElement(By.tagName("img"));
	    
	    System.out.println("Src attribute valu:"+image);
	    
	    

	}
	}
