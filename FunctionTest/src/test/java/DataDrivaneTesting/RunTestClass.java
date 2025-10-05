package DataDrivaneTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class RunTestClass {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
		
		
KeyWordTesting  Loginpg=new KeyWordTesting (driver);
		
		
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
      
		Loginpg.MyAccount();
		Loginpg.Loginbtn();
		Loginpg.inputemail("shivamgupta1307@gmail.com");
		Loginpg.inputpassword("shivam@987");
		Loginpg.Loginpage();


	}

}
