package KeywordDriven1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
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
