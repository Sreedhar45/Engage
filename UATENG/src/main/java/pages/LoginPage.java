package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class LoginPage extends BaseClass{

	
	
	public void openengage() throws Exception {
		driver.get("https://engage-qa.citrincooperman.com/#/createbulkletter");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));



	}

	public void entercredentials() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebElement emailField = wait.until(
				ExpectedConditions.elementToBeClickable(By.id("i0116")));
		emailField.sendKeys("gopi.m@changepond.com");

		WebDriverWait wai = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebElement nextBtn = wait.until(
				ExpectedConditions.elementToBeClickable(By.id("idSIButton9")));
		nextBtn.click();
		//Enter Password

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement pwdField = wait.until(
				ExpectedConditions.elementToBeClickable(By.id("i0118")));
		pwdField.sendKeys("Mot9491012345");


		WebDriverWait Wt = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement Signin = Wt.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='idSIButton9']")));
		Signin.click();

		WebDriverWait Wat = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement Nobtn = Wt.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='idBtn_Back']")));
		Nobtn.click();
		
		/*WebDriverWait wit = new WebDriverWait(driver, Duration.ofSeconds(70));
		WebElement bulkLetterBtn = wit.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//button[normalize-space()='Bulk Letter Generation']")
						)
				);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", bulkLetterBtn);*/

	}
}
