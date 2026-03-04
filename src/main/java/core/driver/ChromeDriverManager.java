package core.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;
import core.utilities.PropertyFileReader;

public class ChromeDriverManager implements BrowserManager {
	WebDriver driver;

	public WebDriver initDriver() {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("start-maximized");
		if (Boolean.parseBoolean(PropertyFileReader.get("headless"))) {
			chromeOptions.addArguments("--headless");
		}

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(chromeOptions);

		return driver;
	}

}
