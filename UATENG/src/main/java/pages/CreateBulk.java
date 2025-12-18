package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class CreateBulk extends BaseClass {

	
	public CreateBulk(WebDriver driver) {
        this.driver = driver;
    }
	
	
	
	public void clickonconfirmyesbutton() throws Exception {

		WebDriverWait confirmbtn = new WebDriverWait(driver, Duration.ofSeconds(70));

		WebElement confmbtn = confirmbtn.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='createBulkletterYes']"))
				);

		confmbtn.click();
		
		
		WebDriverWait okbtn = new WebDriverWait(driver, Duration.ofSeconds(70));

		WebElement okaybtn = okbtn.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='createsuccessOk']"))
				);

		okaybtn.click();


	}
}
