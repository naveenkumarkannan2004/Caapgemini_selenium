package launchingBrowser;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class lauchingEdge {

	public static void main(String[] args) throws Exception {
		EdgeOptions options=new EdgeOptions();
		WebDriver driver=new RemoteWebDriver(new URL("http://localhost:4444"), options);
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(3000);
		driver.quit();
	}

}
