package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class LoginandClienttemplate extends BaseClass{

	
	
	// 1.Browser Launch
		public void openengage() throws Exception {
			driver.get("https://engage-qa.citrincooperman.com/#/createbulkletter");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));



		}
		//2.Entering Credentials
		public void entercredentials() throws Exception {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
			WebElement emailField = wait.until(
					ExpectedConditions.elementToBeClickable(By.id("i0116")));
			emailField.sendKeys("pavithra.g@changepond.com");

			WebDriverWait wai = new WebDriverWait(driver, Duration.ofSeconds(50));
			WebElement nextBtn = wait.until(
					ExpectedConditions.elementToBeClickable(By.id("idSIButton9")));
			nextBtn.click();
			//Enter Password

			WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement pwdField = wait.until(
					ExpectedConditions.elementToBeClickable(By.id("i0118")));
			pwdField.sendKeys("Xoj50462345");


			WebDriverWait Wt = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement Signin = Wt.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='idSIButton9']")));
			Signin.click();

			WebDriverWait Wat = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement Nobtn = Wt.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='idBtn_Back']")));
			Nobtn.click();



		}
		//3.Click on Bulk Letter Generation
		public void ClickBulkLetterGeneration() throws Exception {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement bulkLetterBtn = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//button[normalize-space()='Bulk Letter Generation']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", bulkLetterBtn);



		}
		//4.Click on Bulk Letter in Batch
		public void ClickonBulkLetterinBatch() throws Exception {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement bulkLetterbatch = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//button[text()='Create Bulk Letters in Batch']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", bulkLetterbatch);



		}
		//5. Click On Letters Based On Client
		public void ClickOnLettersBasedOnClient() throws Exception {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement Basedonclient = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//div[@id='client']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", Basedonclient);



		}
		public void ClickOnContinueButton() throws Exception {


			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement continueBtn = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//button[text()='Continue']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

		}

		public void ClickClientIDDropdown() throws Exception {


			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement clientID = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//div[contains(@class,'p-multiselect') and .//div[normalize-space()='Select Clients']]//div[contains(@class,'p-multiselect-trigger')]")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", clientID);

		}
		public void EnteringInSearchbox() throws Exception {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
			WebElement searchfield = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'p-multiselect-filter-container')]//input[@role='textbox']")));
			searchfield.sendKeys("newbuff");





		}

		public void ClickOnClient() throws Exception {



			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement dropdown = wait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//div[text()='Newbuff Associates LLC (129) ']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);


			WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement cancelbtn = wt.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//span[@class='p-multiselect-close-icon pi pi-times ng-tns-c109-4']")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", cancelbtn);



		}
		public void clickLoadclientdetails() throws Exception {

			/*	WebDriverWait ait = new WebDriverWait(driver, Duration.ofSeconds(50));
			WebElement clientdetails = ait.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//div[contains(@class,'accordion-body')]//button[normalize-space()='Load Client Details' and not(@hidden)]")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", clientdetails);*/


			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'accordion-body')]//button[normalize-space()='Load Client Details' and not(@hidden)]"))
					);

			element.click();
		}
		//	WebDriverWait ait = new WebDriverWait(driver, Duration.ofSeconds(50));
		//driver.findElement((By.xpath("//div[contains(@class,'accordion-body')]//button[normalize-space()='Load Client Details' and not(@hidden)]"))).click();




		public void clickontemplate() throws Exception {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//ng-select[contains(@class,'ng-select') and .//div[text()='Select Template']]"))
					);

			element.click();


		}


		public void selecttemplate() throws Exception {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//span[@ng-reflect-ng-item-label='BMFO-Individual Business']"))
					);

			element.click();


		}

		public void selectcode() throws Exception {


			String xpath = "//ng-select[.//div[normalize-space()='Select Code']]//div[contains(@class,'ng-select-container')]";

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			int attempts = 0;
			int maxAttempts = 3;

			while (attempts < maxAttempts) {
				try {
					WebElement element = wait.until(
							ExpectedConditions.elementToBeClickable(By.xpath(xpath))
							);

					element.click();  // normal click
					System.out.println("Clicked successfully on attempt: " + (attempts + 1));
					return; // success → exit method

				} catch (Exception e) {
					attempts++;
					System.out.println("Attempt " + attempts + " failed: " + e.getMessage());

					// Fallback — JS click on last attempt
					if (attempts == maxAttempts) {
						try {
							WebElement element = driver.findElement(By.xpath(xpath));
							((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
							System.out.println("Clicked using JS executor.");
						} catch (Exception jsEx) {
							System.out.println("JS click also failed: " + jsEx.getMessage());
						}
					}
				}
			}

			/*WebDriverWait Wd = new WebDriverWait(driver, Duration.ofSeconds(70));
			WebElement selectcode = Wd.until(
					ExpectedConditions.visibilityOfElementLocated(
							By.xpath("//ng-select[.//div[normalize-space()='Select Code']]//div[contains(@class,'ng-select-container')]")
							)
					);

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectcode);*/

			/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//ng-select[.//div[normalize-space()='Select Code']]//div[contains(@class,'ng-select-container')]"))
					);

			element.click();
			// //ng-select[.//div[contains(@class,'ng-placeholder') and normalize-space()='Select Code']]*/

		}
		public void ClickonCode() throws Exception {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//ng-dropdown-panel//span[contains(@class,'ng-option-label') and contains(normalize-space(),'1120')]"))
					);

			element.click();


		}

		public void ClickonEdit() throws Exception {

			/*	By editIcon = By.xpath("//i[@class='edit-feild-icon dark']");

			WebElement edit = wait.until(
			    ExpectedConditions.elementToBeClickable(editIcon)
			);

			((JavascriptExecutor) driver)
			        .executeScript("arguments[0].click();", edit);*/

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement element = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='edit-feild-icon dark']"))
					);

			element.click();
		}



		public void ClickOnParagraphQuestions() throws Exception {

			/*	By editIcon = By.xpath("//i[@class='edit-feild-icon dark']");

				WebElement edit = wait.until(
				    ExpectedConditions.elementToBeClickable(editIcon)
				);

				((JavascriptExecutor) driver)
				        .executeScript("arguments[0].click();", edit);*/

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement br = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Provide recommendations']"))
					);

			br.click();

			WebDriverWait wb = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement payroll = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Outsource Payroll']"))
					);

			payroll.click();


			WebDriverWait web = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement taxservice = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_102i_0']"))
					);

			taxservice.click();

			WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement tourservices = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_103i_0']"))
					);

			tourservices.click();

			WebDriverWait rs = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement royaltyservices = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_104i_0']"))
					);

			royaltyservices.click();

			WebDriverWait lt = new WebDriverWait(driver, Duration.ofSeconds(20));

			WebElement languagetype = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_105i_3']"))
					);

			languagetype.click();

			/*WebDriverWait lt = new WebDriverWait(driver, Duration.ofSeconds(20));

			WebElement languagetype = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_105i_1']"))
					);

			languagetype.click();*/



			WebDriverWait af = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement adminfee = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_106i_0']"))
					);

			adminfee.click();


			WebDriverWait s = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement singers = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Single Signer']"))
					);

			singers.click();




			WebDriverWait st = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement servicetype = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_108i_1']"))
					);

			servicetype.click();




			WebDriverWait ba = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement bankaccountsadded = ba.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='sq_109i_1']"))
					);

			bankaccountsadded.click();


		}

		public void clickonsubmitbutton() {

			WebDriverWait sb = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement submitbutton = sb.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submitQuestionBlocks']"))
					);

			submitbutton.click();


		}

		public void clickonokbutton() {

			WebDriverWait okbtn = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement okaybutton = okbtn.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='successBlocksOk']"))
					);

			okaybutton.click();


		}

		public void clickonnextbutton() {

			WebDriverWait nxtbtn = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement nextbutton = nxtbtn.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Next']"))
					);

			nextbutton.click();


		}




		public void clickoncreatebulkbutton() {

			WebDriverWait ctbtn = new WebDriverWait(driver, Duration.ofSeconds(70));

			WebElement createbulkbutton = ctbtn.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Create Bulk letter']"))
					);

			createbulkbutton.click();


		}
}
