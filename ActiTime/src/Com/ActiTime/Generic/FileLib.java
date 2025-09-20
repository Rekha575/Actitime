package Com.ActiTime.Generic;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * This is a generic class which contains generic methods which can be used for reading data from property file,  
 * Excel file and write data into excel file
 * @author Rekha V
 *
 */
public class FileLib {
	
	/**
	 * It is a generic method to read data from property file
	 * @param key
	 * @return it will return the value of the mentioned key
	 * @throws IOException
	 */
	public String readPropertyData(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream("./Data/CommonData.properties.txt");
		Properties p = new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;	
	}
	
	/**
	 * It is a generic method to read String data from excel file
	 * @param sheetName @param row @param cell
	 * @return The string data present in mentioned sheetname, row index, cell index
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readExcelData(String sheetName, int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./Data/TestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(row).getCell(cell).getStringCellValue();
		return data;	
	}
	
	/**
	 * It is a generic method to write the data into mentioned sheetName, row index, cell index
	 * @param sheetName @param row @param cell @param cellValue
	 * @throws IOException
	 */
	public void writeExcelData(String sheetName, int row, int cell, String cellValue) throws IOException
	{
		FileInputStream fis = new FileInputStream("./Data/TestScript.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(row).getCell(cell).setCellValue(cellValue);
		FileOutputStream fos = new FileOutputStream("./Data/TestScript.xlsx");
		wb.write(fos);	
	}
}
