package ShivamGupta;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class1Practice {

	
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.oracle.com/in/java/technologies/downloads/#jdk17-windows");

		String s =driver.getCurrentUrl();

		System.out.println(s);
	}

}
