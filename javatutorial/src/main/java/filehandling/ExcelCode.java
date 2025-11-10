package filehandling;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelCode {
	
	/*
	FileInputStream f: Used to read the Excel file from your system.

	XSSFWorkbook w: Represents the entire .xlsx Excel workbook.

	XSSFSheet sh: Represents one sheet inside the workbook */
	
	static FileInputStream f;
	static XSSFWorkbook w;
	static XSSFSheet sh;

	public static String readStringData(int row, int col) throws IOException {
		f = new FileInputStream("D:\\Eclipse-Java\\ObsquraWorkspace\\javatutorial\\src\\main\\resources\\sampledata.xlsx");
		w = new XSSFWorkbook(f);
		sh = w.getSheet("Sheet1");
		XSSFRow r = sh.getRow(row);
		XSSFCell c = r.getCell(col);
		return c.getStringCellValue();

	}

	public static String readIntegerData(int row, int col) throws IOException {
		f = new FileInputStream("D:\\Eclipse-Java\\ObsquraWorkspace\\javatutorial\\src\\main\\resources\\sampledata.xlsx");
		w = new XSSFWorkbook(f);
		sh = w.getSheet("Sheet1");
		XSSFRow r = sh.getRow(row);
		XSSFCell c = r.getCell(col);
		int val =   (int) c.getNumericCellValue();  //convert double to int using typecasting
		return String.valueOf(val);   //convert int to string using valueOf() method
		//return val;
	
	}

}
