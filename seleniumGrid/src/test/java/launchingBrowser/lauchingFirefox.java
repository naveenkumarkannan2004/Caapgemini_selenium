package launchingBrowser;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class lauchingFirefox {

	public static void main(String[] args) throws Exception {
		FirefoxOptions options=new FirefoxOptions();
		WebDriver driver=new RemoteWebDriver(new URL("http://localhost:4444"), options);
		driver.get("https://www.selenium.dev/downloads/");
		Thread.sleep(3000);
		driver.quit();

	}

}
