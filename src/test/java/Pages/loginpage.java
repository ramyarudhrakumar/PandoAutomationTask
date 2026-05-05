package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.FileUtility;

public class loginpage {
WebDriver driver;
FileUtility flib = new FileUtility();
	public loginpage(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//input[@type='text']")
	private WebElement usernameTextField;
	
	@FindBy(xpath="//input[@type='password']")
	private WebElement passwordTextField;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginBuon;
	//button[@type='sub
	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public void setUsernameTextField(WebElement usernameTextField) {
		this.usernameTextField = usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public void setPasswordTextField(WebElement passwordTextField) {
		this.passwordTextField = passwordTextField;
	}

	public WebElement getLoginBuon() {
		return loginBuon;
	}

	public void setLoginBuon(WebElement loginBuon) {
		this.loginBuon = loginBuon;
	}
	public void loginoApp(String username, String password) throws Throwable {
		String Url=flib.getDataFromProperties("url");
		
		 driver.get(Url);
		 Thread.sleep(2000);
		 usernameTextField.sendKeys(username);
		 
		 passwordTextField.sendKeys(password);
		 loginBuon.click();
	}
}
