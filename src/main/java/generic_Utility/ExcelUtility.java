package generic_Utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelUtility {
	@Test
	public String getexcelvalues(String sheetname,int rownum,int colnum) throws EncryptedDocumentException, IOException
	{
FileInputStream fis=new FileInputStream("./src/test/resources/TestData/demo.xlsx");
Workbook wb = WorkbookFactory.create(fis);
wb.close();
  String data = wb.getSheet(sheetname).getRow(rownum).getCell(colnum).getStringCellValue();
  return data;
}

	
	public int getRowCount(String sheetname) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/demo.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetname).getLastRowNum();
		return rowcount;
	}
	
	public void setdataintoExcel(String sheetname,int rownum,int col,String data) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/demo.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		Row row = sh.getRow(rownum);
		Cell cel = row.createCell(col);
		cel.setCellType(CellType.STRING);
		cel.setCellValue(data);
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestData/demo.xlsx");
		wb.write(fos);
		wb.close();
	
	}

}
