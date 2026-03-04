package core.constants;

public final class GlobalConstants {

	private GlobalConstants() {
	}

	public static final String RUNSETUP = System.getProperty("user.dir") + "/resources/testdata/RunSetup.csv";
	public static final String CONFIG = System.getProperty("user.dir") + "/resources/config/config.properties";
	public static final String SCREENSHOT_FOLDER = System.getProperty("user.dir") + "/Screenshots/";
	public static final String EXTENTREPORT_HTML = System.getProperty("user.dir") + "/reports/ExtentReport.html";
	public static final String EXTENTREPORT_CONFIG = System.getProperty("user.dir")
			+ "/resources/config/ExtentReport.properties";

}
