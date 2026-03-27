package dataProvider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class readingdatafromDataProvider {
	@DataProvider(name="Keyvaluedata")
	Object[][] getdata(){
		return new Object[][] {
			{"Key","Value",0},
			{"username","password",1},
			{"Admin","admin123",2}
//			{"Key"},
//			{"username"},
//			{"Admin"}
		};
	}
	
	@DataProvider(name="Keyvaluedata1")
	Object[][] getdata1(){
		return new Object[][] {
			{"browser","Chrome",0},
			{"username","password",1},
			{"Admin","admin123",2}			
		};
	}
	@Test(dataProvider = "Keyvaluedata1")
	public void readInfofromdataprovider(String key,String value,int no) {
		System.out.println("Key is "+key+" value is "+value+" "+no);
	}
	
}
