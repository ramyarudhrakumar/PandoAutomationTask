package BaseClass;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.junit.AfterClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Pages.loginpage;
import Utilities.FileUtility;



public class BaseTest {
	public static WebDriver driver;
	FileUtility flib = new FileUtility();
	
	
@BeforeClass
public void launchBrowser() throws Throwable {
String Browser = flib.getDataFromProperties("browser");

if(Browser.equals("chrome")) {
	
	//Map<String,Object> map = new HashMap<>();
	//map.put("profile.default_content_setting_values.notifications",2);
	ChromeOptions options  = new ChromeOptions();
	//options.setExperimentalOption("pref", map);
	options.addArguments("--disable notifications--");
	driver = new ChromeDriver(options);
}else if(Browser.equals("firefox")) {
	driver = new FirefoxDriver();
}else {
	driver = new ChromeDriver();
}
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
@BeforeMethod
public void loginToApp() throws Throwable {
	String Username = flib.getDataFromProperties("username");
	String Password = flib.getDataFromProperties("password");
	loginpage lp = new loginpage(driver);
	
	
			
	lp.loginoApp(Username, Password);

	 
	 
}
@AfterClass
public void QuitBrowser() {
	if(driver!=null) {
		driver.close();
		driver.quit();
	}
}
}
