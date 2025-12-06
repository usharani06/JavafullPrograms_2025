import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Excel_Read {

	public static void main(String[] args) throws FileNotFoundException
	{
		// TODO Auto-generated method stub
		FileInputStream  file= new FileInputStream("C:\\Users\\durga\\.eclipse\\TestData.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(file);

	}

}

