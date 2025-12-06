package Newtask;
import com.jacob.activeX.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Test;

import com.jacob.activeX.ActiveXComponent;
import com.jacob.com.ComThread;
import com.jacob.com.Dispatch;
import com.jacob.com.Variant;

public class Test1
{

	//ActiveXComponent excel=null;
	Dispatch Workbooks=null;
	@Test
	public void case1()
	{ 
	                 
	    File file = new File("C:\\Task\\Book2.xlsm");
		if(file.exists())
		{
			System.out.println("File available");
		}
		else
		{
			System.out.println("File not Available");
		}
		
		try
		{
			System.setProperty("jacob.dll.path", "C:\\Program Files\\Java\\jdk-17\\bin\\jacob-1.21-x86.dll");
			//System.setProperty("java.library.path","C:\\Program Files\\Java\\jdk-17\\bin");
			System.out.println(System.getProperty("java.library.path"));
		//	System.loadLibrary("jacob-1.21-x86.dll");
			//System.out.println("=============");
			

			ComThread.InitMTA();
			ActiveXComponent excel = new ActiveXComponent("Excel.Application");
			System.out.println("=============");
			excel.setProperty("visible", new Variant(true));
			Dispatch workbooks =excel.getProperty("workbooks").toDispatch();
			Dispatch workbook = Dispatch.call(workbooks, "open","C:\\Task\\Book2.xlsm").toDispatch();
			String macroName = "Book2"; 
			 Dispatch.call(excel, "Run", macroName);
			  excel.invoke("Quit");
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally 
		{
			ComThread.Release();
			System.out.println("Completed ");
		}
}
	}