import java.io.File;

import org.junit.Test;

import com.jacob.activeX.ActiveXComponent;
import com.jacob.com.Dispatch;
import com.jacob.com.Variant;
public class Test1_orginalcode
{

	ActiveXComponent excel=null;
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
			System.setProperty("java.library.path","C:\\Program Files (x86)\\java\\jre1.8.0_65\\bin");
			/*System.out.println(System.getProperty("java.library.path"));
			System.loadLibrary("jacob-1.18-x64");
			excel = new ActiveXComponent("Excel.Application");
			excel.setProperty("visible", new Variant(true));
			Dispatch workbooks =excel.getProperty("workbooks").toDispatch();
			Dispatch workbook = Dispatch.call(workbooks, "open","C:\\Task\\Book2.xlsm").toDispatch();*/
			System.loadLibrary("jacob-1.21-x86.dll");
			System.out.println(System.getProperty("java.library.path"));
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally 
		{
			System.out.println("Completed ");
		}
	}
}
