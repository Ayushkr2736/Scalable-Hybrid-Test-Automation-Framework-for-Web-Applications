package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;
import core.constants.GlobalConstants;
import core.decorators.Driver;
import core.decorators.DriverBase;
import core.decorators.DriverLogger;
import core.driver.DriverManager;
import core.logsetup.Log;
import core.utilities.PropertyFileReader;
import pages.HomePage;
import pages.MyAccountPage;
import pages.UserRegistrationPage;
import pages.pagesections.MainMenuSection;

public class BaseTest {
	public Driver driver;

	protected MyAccountPage myaccountsPage;
	protected UserRegistrationPage userRegistrationPage;
	protected HomePage homePage;
	protected MainMenuSection mainMenuSection;

	String url;

	public BaseTest() {
		PropertyFileReader.readFile(GlobalConstants.CONFIG);
		url = PropertyFileReader.get("baseURL");
	}

	@Parameters({ "browser" })
	@BeforeMethod
	public void testInit(@Optional String browser) throws Exception {
		if (browser == null || browser.isEmpty()) {
			browser = PropertyFileReader.get("browser");
		}

		// Setup the driver of type Driver
		driver = new DriverLogger(new DriverBase());

		// Add the Driver to Threadlocalmap from DriverManager
		DriverManager.setDriver(driver);
		Log.info("Driver set up Successfull.");

		// Getting the driver from the Threadlocal internal hashmap
		DriverManager.getDriver().start(browser);
		Log.info("Browser " + browser + " started.");

		homePage = new HomePage();
		myaccountsPage = new MyAccountPage();
		userRegistrationPage = new UserRegistrationPage();

	}

	@AfterMethod
	public void testCleanup() {
		if (DriverManager.getDriver() != null) {
			DriverManager.removeDriver();
		}
		Log.info("Driver quit successfully.");

	}
}
