package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Read {

	public static void main(String[] args) throws IOException
	{
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream("C:\\Users\\durga\\.eclipse\\TestData.xlsx");
		XSSFWorkbook workbook= new XSSFWorkbook(file);
		XSSFSheet sheet= workbook.getSheet("Sheet1");
	//	XSSFCell data=sheet.getRow(1).getCell(1);
		//String row = data.toString();
		int totalrows=sheet.getLastRowNum();
		int totalcolumn=sheet.getRow(0).getLastCellNum();
		for(int i=0;i<=totalrows;i++ )
		{
			for(int j=0;j<=totalcolumn;j++)
			{
				XSSFCell data=sheet.getRow(i).getCell(j);
				System.out.println(data);
			}
			
		}
		
		
		

	}

}
