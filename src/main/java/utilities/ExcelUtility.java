package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	
	static FileInputStream f;//to read input details from a file & inbuilt class
	static XSSFWorkbook wb;//to read details from the workbook
	static XSSFSheet   sh;//to read details from the sheet
	
	public static String getStringData(int a,int b,String sheet) throws IOException
	{
		
		String filePath = Constant.TESTDATAFILE;
		f=new FileInputStream(filePath);//file path stored in variable  f
		wb= new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);  //3rd parameter
		XSSFRow r =sh.getRow(a);//XSSRow is a class-TO READ DETAILS FROM the row
		XSSFCell c = r.getCell(b);//XSSFCell is a class-TO READ DETAILS FROM the cell
		//getRow-to get details from row
		//getCell-to get details from cell
		//getStringCellValue-is a method to get the string value from the cell
		return c.getStringCellValue();
	}
	//getNumericCellValue-to get numbers from the cell,always cell values are double
	public static String getIntData(int a,int b,String sheet) throws IOException
	{
		
		String filePath = Constant.TESTDATAFILE;
		f=new FileInputStream(filePath);
		wb=new XSSFWorkbook(f);
		sh=wb.getSheet(sheet);
		XSSFRow r =sh.getRow(a);
		XSSFCell c=r.getCell(b);
		int value=(int)c.getNumericCellValue();//type casting to int
		return String.valueOf(value);		//type conversion to string
	}
	
	public static String getStringDataFromFile(String filePath, String sheetName, int rowIndex, int colIndex) throws IOException {

	    FileInputStream f = new FileInputStream(filePath);
	    XSSFWorkbook wb = new XSSFWorkbook(f);
	    XSSFSheet sh = wb.getSheet(sheetName);

	    if (sh == null) {
	        throw new RuntimeException("Sheet not found: " + sheetName);
	    }

	    XSSFRow row = sh.getRow(rowIndex);
	    XSSFCell cell = row.getCell(colIndex);

	    switch (cell.getCellType()) {
	        case STRING:
	            return cell.getStringCellValue();

	        case NUMERIC:
	            return String.valueOf((int) cell.getNumericCellValue());

	        case BOOLEAN:
	            return String.valueOf(cell.getBooleanCellValue());

	        default:
	            return "";
	    }
	}
	
	public static int getIntDataFromFile(String filePath, String sheetName, int rowIndex, int colIndex) throws IOException {

	    FileInputStream f = new FileInputStream(filePath);
	    XSSFWorkbook wb = new XSSFWorkbook(f);
	    XSSFSheet sh = wb.getSheet(sheetName);

	    // 🔒 Safety checks
	    if (sh == null) {
	        throw new RuntimeException("Sheet not found: " + sheetName);
	    }

	    XSSFRow row = sh.getRow(rowIndex);
	    if (row == null) {
	        throw new RuntimeException("Row not found at index: " + rowIndex);
	    }

	    XSSFCell cell = row.getCell(colIndex);
	    if (cell == null) {
	        throw new RuntimeException("Cell not found at column: " + colIndex);
	    }

	    // ✅ Handle numeric & string safely
	    switch (cell.getCellType()) {

	        case NUMERIC:
	            return (int) cell.getNumericCellValue();

	        case STRING:
	            return Integer.parseInt(cell.getStringCellValue().trim());

	        default:
	            throw new RuntimeException("Unsupported cell type for integer at row "
	                    + rowIndex + " col " + colIndex);
	    }
	}

}
