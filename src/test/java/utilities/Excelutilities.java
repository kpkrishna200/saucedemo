package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutilities {

	public static String getCellValue(String xl,String sheet,int r,int c)
	{
		try {
			
			FileInputStream fi= new FileInputStream(xl);//path
			XSSFWorkbook wb=new XSSFWorkbook(fi);//to get workbook
			XSSFCell cell=wb.getSheet(sheet).getRow(r).getCell(c);//to get cell details
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else
			{
				return cell.getRawValue();//getrawvalue -convert numeric to string
			}
	
			
		} catch (Exception e) {
			return "";
		}
	}
	
	public static int getRowCount(String xl,String sheet)
	{
		try {
		FileInputStream fi=new FileInputStream(xl);
		XSSFWorkbook wb=new XSSFWorkbook(fi);
		return wb.getSheet(sheet).getLastRowNum();
		}
		catch(Exception e)
		{
			return 0;
		}
	}
}
