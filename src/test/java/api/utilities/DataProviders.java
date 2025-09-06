package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	

	// DataProvider 1
	@DataProvider(name = "DummyData")
	public String[][] getData() throws IOException {
		
		
		String path = ".\\TestData\\Data.xlsx";// taking xl file from testData

		ExcelUtility xlutil = new ExcelUtility(path);// creating an object for XLUtility

		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);

		String dataArray[][] = new String[totalrows][totalcols];// created for two dimension array which can store the
																// data user and password

		for (int i = 1; i <= totalrows; i++) // 1 //read the data from xl storing in two deminsional array
		{
			for (int j = 0; j < totalcols; j++) // 0 i is rows j is col
			{
				dataArray[i - 1][j] = xlutil.getCellData("Sheet1", i, j); // 1,0
			}
		}
		return dataArray;// returning two dimension array

	}

	// Data provider 2
	
	@DataProvider(name = "userNames")
	public String[] getUserNames() throws IOException {
		
		
		String path = ".\\TestData\\Data.xlsx";// taking xl file from testData

		ExcelUtility xlutil = new ExcelUtility(path);// creating an object for XLUtility

		int totalrows = xlutil.getRowCount("Sheet1");

		String userArray[] = new String[totalrows];// created for two dimension array which can store the
																// data user and password

		for (int i = 1; i <= totalrows; i++) // 1 //read the data from xl storing in two deminsional array
		{
			
			
			userArray[i - 1] = xlutil.getCellData("Sheet1", i, 1); // 1,0
			
		}
		return userArray;// returning two dimension array

	}
	

	// Data provider 3

}
