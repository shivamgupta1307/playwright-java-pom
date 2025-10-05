package Selenium10;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day1Data {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
	//	driver.manage().window().maximize();
		driver.get("https://www.shivaconceptsolution.com/backupmain/test.html");
        
		driver.manage().window().maximize();
	}

}
