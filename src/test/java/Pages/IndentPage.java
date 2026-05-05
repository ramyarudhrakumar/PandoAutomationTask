package Pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IndentPage {
WebDriver driver;

	public IndentPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[@class='btn header_pbtn']")
	private WebElement AddButton;
	
	@FindBy(xpath="//span[text()='Add Source location']")
	private WebElement AddSourceLocation;
	
	@FindBy(xpath="//input[@placeholder='Search by DEPOT Name, city or ID']")
	private WebElement searchDepotName;
	
	@FindBy(xpath="//span[text()='Add']")
    private WebElement sourceAddButton;
	
	@FindBy(xpath="//table/tbody/tr/td[1]")
	private WebElement selectCheckBox;
	
	@FindBy(xpath="//span[text()='/Edit']")
	private WebElement addorEditDropOff;
	@FindBy(xpath="//label[text()='Delivery Type']/following-sibling::div")
	private WebElement selectDeliveryType;
	@FindBy(xpath="//label[text()='Vehicle type']/following-sibling::div")
	private WebElement selectVehicleType;
	@FindBy(xpath="//span[text()='FTL']")
	private WebElement selectDelivery;
	@FindBy(xpath="//input[@placeholder='Search by Depot Name, City or ID']")
	private WebElement searchbyDepotnameCty;
	
	@FindBy(xpath="(//span[text()=' trichydepot ']/preceding::span[@class='el-checkbox__input'])[1]")
	private WebElement selectDepot;
	
	@FindBy(xpath="//input[@type='number']")
	private WebElement BaseFrieght;
	public WebDriver getDriver() {
		return driver;
	}



	


	public void addSource() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(AddButton));
		AddButton.click();
		AddSourceLocation.click();
		searchDepotName.sendKeys("D123456");
		wait.until(ExpectedConditions.elementToBeClickable(selectCheckBox));
		selectCheckBox.click();
	    sourceAddButton.click();
		
	}
	public void addDropOff() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(addorEditDropOff));
		addorEditDropOff.click();
		searchbyDepotnameCty.sendKeys("trichydepot");
		wait.until(ExpectedConditions.visibilityOf(selectDepot));
		selectDepot.click();
		
		Alert al = driver.switchTo().alert();
		al.accept();
		
		wait.until(ExpectedConditions.elementToBeClickable(sourceAddButton));
		sourceAddButton.click();
	}
	
	
}
