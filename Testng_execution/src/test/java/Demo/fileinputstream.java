package Demo;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class fileinputstream {
	@Test
	public void readData() throws IOException{
		FileInputStream fs=new FileInputStream("./src/main/java/commondata/commonData.properties");
		Properties prop=new Properties();
		prop.load(fs);
		String url=prop.getProperty("url");
		System.out.println("URL "+url);
		String browser=prop.getProperty("browser");
		String un=prop.getProperty("username");
		String pass=prop.getProperty("password");
		System.out.println("browser "+browser);
		System.out.println("username "+un);
		System.out.println("password "+pass);

		
		
	}

}
