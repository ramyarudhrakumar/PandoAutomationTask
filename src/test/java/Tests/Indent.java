package Tests;

import java.io.IOException;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import BaseClass.BaseTest;
import Pages.IndentPage;
import Utilities.FileUtility;

public class Indent extends BaseTest {
FileUtility flib = new FileUtility();
@Test
public void createIndent() throws Throwable {
	String url  = flib.getDataFromProperties("url");
	IndentPage ip = new IndentPage(driver);
    ip.addSource();
    ip.addDropOff();
}
}
