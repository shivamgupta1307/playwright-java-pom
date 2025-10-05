package DataDrivanTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FirstTestData {

	public static void main(String args[]) throws IOException {
		XSSFWorkbook ExcelWBook;
		XSSFSheet ExcelWSheet;

		File Excelfile = new File("C:\\Users\\shivam gupta\\OneDrive\\Desktop\\EroomRentData.xlsx");

		FileInputStream inputStream = null;

		try {
			inputStream = new FileInputStream(Excelfile);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		ExcelWBook = new XSSFWorkbook(inputStream);

		ExcelWSheet = ExcelWBook.getSheetAt(0);

		int TotalRow = ExcelWSheet.getLastRowNum() + 1;

		int TotalCell = ExcelWSheet.getRow(0).getLastCellNum();

		for (int row = 0; row < TotalRow; row++) {
			for (int cell = 0; cell < TotalCell; cell++) {
				System.out.print(ExcelWSheet.getRow(row).getCell(cell).toString());
				System.out.print("\t");
			}
			System.out.println();
		}

	}
}
