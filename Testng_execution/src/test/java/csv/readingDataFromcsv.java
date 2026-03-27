package csv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.testng.annotations.Test;

public class readingDataFromcsv {
	@Test
	public void readCsv() throws IOException {
		String line="";
		BufferedReader br=new BufferedReader(new FileReader("D:\\Downloads\\sample.csv"));
		while((line=br.readLine())!=null) {
			String data[]=line.split(",");
			String d1=data[0];
			String d2=data[1];
			System.out.println(d1);
			//System.out.println(d2);
		}
		
		
	}
}
