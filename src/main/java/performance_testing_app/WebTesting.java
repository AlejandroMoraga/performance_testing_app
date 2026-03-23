package performance_testing_app;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.chrome.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class WebTesting {
	private static WebDriver localDriver;

	public static WebDriver getDriver() {
		return localDriver;
	}

	public static void initSystemProperties() {
		// Collect path to drivers
		Path currentRelativePath = Paths.get("");

		String geckoDriverName = "geckodriver.exe";
		String geckoPath = Paths.get(currentRelativePath.toAbsolutePath().toString(), "drivers/", geckoDriverName).toString();
		geckoPath = geckoPath.replace("\\", "/");

		String chromeDriverName = "chromedriver.exe";
		String chromePath = Paths.get(currentRelativePath.toAbsolutePath().toString(), "drivers/", chromeDriverName).toString();
		chromePath = chromePath.replace("\\", "/");
				
		// Firefox Driver
		System.setProperty("webdriver.gecko.drivers", geckoPath);
		
		// Chrome Driver
		System.setProperty("webdriver.chrome.drivers", chromePath);
	}

	public static WebDriver launchDriver(String siteUrl, String browser) {
		if (browser.equals("firefox")) {
			// Set options for Firefox
			FirefoxOptions options = new FirefoxOptions();
            //options.addPreference("browser.startup.page", 1);
            options.addArguments("--start-maximized=");
            options.setAcceptInsecureCerts(true);
            //options.addArguments("--headless=new");
				
			// Browser is launched on creation of the driver
			//quitDriver();
			localDriver = new FirefoxDriver(options);
            localDriver.get(siteUrl);
		} else if (browser.equals("chrome")) {
			// Set options for Chrome
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized=");
            options.addArguments("--disable-blink-features=AutomationControlled");
            //options.addArguments("--headless=new");
            options.setAcceptInsecureCerts(true);
							
			// Browser is launched on creation of the driver
			//quitDriver();
			localDriver = new ChromeDriver(options);
            localDriver.get(siteUrl);
			
			// Fix visible tab for ChromeDriver
			//System.out.println(tabs.get(1));
			//localDriver.switchTo().window(tabs.get(1));
		}
		return localDriver;
	}
	
	public static void quitDriver() {
		if (localDriver != null) {
			localDriver.quit();
			localDriver = null;
		}
	}
}
