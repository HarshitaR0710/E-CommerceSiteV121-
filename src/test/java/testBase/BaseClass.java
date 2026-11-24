package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager; //Log4j
import org.apache.logging.log4j.Logger; //Log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.Browser;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	public Properties p;
	public Logger logger;

	@BeforeClass(groups = { "Sanity", "Smoke", "Master", "Datadriven" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException
//	public void setup() throws IOException
	{
		// logger.info("===== LOGGER TEST =====");
		// loading config file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);

		//String url = "http://localhost:4444/wd/hub";
		String url = "http://localhost:4444/";
		logger = LogManager.getLogger(this.getClass());

		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			if (os.equalsIgnoreCase("Windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (os.equalsIgnoreCase("Linux")) {
				capabilities.setPlatform(Platform.LINUX);
			} else if (os.equalsIgnoreCase("Mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No matching OS");
				return;
			}
			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("edge");
				break;
			case "ff":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println("Invalid browser name" + br);
				return;
			}
			driver = new RemoteWebDriver(new URL(url), capabilities);
		}

	//	br = p.getProperty("browser");

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch (br.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "ff":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid browser name" + br);
				return;
			}
		}

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(p.getProperty("appURL"));
		// wait
		driver.manage().window().maximize();
	}

	@AfterClass(groups = {"Sanity","Master","Regression", "DataDriven"})
	public void tearDown()
	{
		driver.quit();
	}

	public String randomString() {
		String generatedString = RandomStringUtils.randomAlphabetic(5).toLowerCase();
		return generatedString;
	}

	public String randomNumeric() {
		String generatedNumeric = RandomStringUtils.randomNumeric(10);
		return generatedNumeric;
	}

	public String randomAlphaNumeric() // pwd
	{
		String generatedString = RandomStringUtils.randomAlphabetic(5).toLowerCase();
		String generatedNumeric = RandomStringUtils.randomNumeric(10);
		return generatedString + "@" + generatedNumeric;
	}

	public String captureScreen(String tname) throws IOException { // acc to this method we need to create screenshots
																	// folder manually

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;
	}

}
