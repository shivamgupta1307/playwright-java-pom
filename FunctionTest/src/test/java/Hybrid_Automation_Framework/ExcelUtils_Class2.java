package Hybrid_Automation_Framework;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils_Class2 {
	
	static XSSFWorkbook workbook;
	static XSSFSheet   sheet;
	
	public static void setExcelFile(String path,String sheetName) throws Exception
	{
		FileInputStream fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheetName);
	}
	public static String getCellData(int row ,int column)
	{
		
		Cell cell=sheet.getRow(row).getCell(column);
		String cellData=cell.getStringCellValue();
		return cellData;
		
	}
	
		
	}
	




