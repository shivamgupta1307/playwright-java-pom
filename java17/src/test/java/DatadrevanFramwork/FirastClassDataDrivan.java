package DatadrevanFramwork;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirastClassDataDrivan 
{
	public static void main (String args[]) throws IOException
	{
	
	XSSFWorkbook XSSFWBook;
	XSSFSheet  XSSFWSheet;
	
	File FileExcel=new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");
	
	FileInputStream inputstream=null;
	
	try 
	{
		
		inputstream=new FileInputStream(FileExcel);
		
	}
	catch(FileNotFoundException e)
	{
		e.printStackTrace();
	}
	
	XSSFWBook=new XSSFWorkbook(inputstream);
	
	XSSFWSheet = XSSFWBook.getSheetAt(0);
	
	int Row= XSSFWSheet.getLastRowNum()+1;
	
	
	int Cell=XSSFWSheet.getRow(0).getLastCellNum();
	
	for(int r=1;r<Row;r++)
	{
		WebDriver driver=new ChromeDriver();
    	driver.get("https://www.eroomrent.in/ownerlogin.php");
    	driver.findElement(By.name("txtEmail")).sendKeys(XSSFWSheet.getRow(r).getCell(0).toString());
    	driver.findElement(By.name("txtPassword")).sendKeys(XSSFWSheet.getRow(r).getCell(1).toString());
    	
    	driver.findElement(By.name("btnsubmit")).click();
		
		 
		
		
	}
	System.out.println();
	
	
}
}
