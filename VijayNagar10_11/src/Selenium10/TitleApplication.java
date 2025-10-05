package Selenium10;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleApplication {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.eroomrent.in/");
		
		String title=driver.getTitle();
		System.out.println("Title="+title);
		
		String expected = "EROOMRENT :- Flats, House, Rooms for rent at PG Prices without broker | Furnished/Unfurnished Apartments for rent | EroomRent";
		
		if(title.equals(expected))
				{
			System.out.println("This is title pass");
			System.out.println(title);
		}
		else
		{
			System.out.println("This is title fail");
		}
//EROOMRENT
	}

}
