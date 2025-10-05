package Nishi;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.shivaconceptsolution.com/backupmain/test3.html");

		driver.findElement(By.xpath("/html/body/input[1]")).click();
       String s=driver.switchTo().alert().getText();
        System.out.println(s);
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//html/body/input[2]")).click();
        String s1=driver.switchTo().alert().getText();
        System.out.println(s1);
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//html/body/input[3]")).click();
        String s2=driver.switchTo().alert().getText();
        Thread.sleep(2000);
        System.out.println(s2);
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
	
	}

}
