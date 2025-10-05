package TTSselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class First {

	public static void main(String[] args) {
		WebDriver driver;

		//Setting system properties of ChromeDriver 
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");

		//Creating an object of ChromeDriver
		ChromeDriver driver1 = new ChromeDriver();

		//launching the specified URL 
		driver1.get("https://www.eroomrent.in/");
		String title=driver1.getTitle();
		
		System.out.print(title);
		// driver1.close();
	     driver1.quit();
		}
		
	

}
