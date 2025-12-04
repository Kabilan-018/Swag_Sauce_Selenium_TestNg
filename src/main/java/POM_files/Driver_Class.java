package POM_files;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver_Class {
	
	WebDriver dr;
	static String url;
	
	public Driver_Class(String url) {
		this.url = url;
	}

	public  WebDriver launch_browser() {
		dr = new EdgeDriver();
		dr.get(url);
		dr.manage().window().maximize();
		return dr;
		
	}
	
	public static String Excel_Data(int i, int j) throws IOException {
		String fileName = "SwagsLabs_Data.xlsx";
		String SheetNo = "Sheet1";
		FileInputStream file = new FileInputStream(fileName);
		XSSFWorkbook book = new XSSFWorkbook(file);
		XSSFSheet sheet = book.getSheet(SheetNo);
		XSSFRow row = sheet.getRow(i);
		XSSFCell col = row.getCell(j);
		String str = col.getStringCellValue();
		return str;
	}
	
}
