package Page_Object_Model_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Without_page_factory_Class {
	
	
	WebDriver driver;

	Without_page_factory_Class(WebDriver d) {
	
	this.driver=d;
	}



	By MyAccount=By.partialLinkText("My Account");
	By LoginBtn=By.linkText("Login");
	By EmailBox=By.id("input-email");
	By PassWord=By.id("input-password");
	By ClickNext=By.cssSelector("input[value='Login']");
	By LogoutBtn=By.linkText("Logout");
	
	
	public  void clickMyAct()
	{
		driver.findElement(MyAccount).click();
	}
	
	public void clickLogin()
	{
	 driver.findElement(LoginBtn).click();	
	}

	public void emailBox(String email)
	{
		driver.findElement(EmailBox).sendKeys(email);;
	}
	public void passWdBox(String pass)
	{
		driver.findElement(PassWord).sendKeys(pass);;
	}
	public void clickNextpg()
	{
		driver.findElement(ClickNext).click();
		
	}
	public void logoutPage ()
	{
		driver.findElement(LogoutBtn).click();
	}

		
}

