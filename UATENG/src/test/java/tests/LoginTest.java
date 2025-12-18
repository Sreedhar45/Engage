package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {

	
	LoginPage login=new LoginPage();
	//LoginPage login = new LoginPage(driver);
	WebDriver driver = new ChromeDriver();


	@Test(priority=1)
	public void launchBrowser() throws Exception {

		login.driver = this.driver;  
		login.openengage();

	}
	@Test(priority=2)
	public void entercredentials() throws Exception {

		login.driver = this.driver;  
		login.openengage();
		login.entercredentials();

	}
}
