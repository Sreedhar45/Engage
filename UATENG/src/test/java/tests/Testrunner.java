package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pages.CreateBulk;
import pages.LoginandClienttemplate;

public class Testrunner {

	
	LoginandClienttemplate template=new LoginandClienttemplate();

	WebDriver driver = new ChromeDriver();
	
	CreateBulk bulk = new CreateBulk(driver);



	@Test(priority=1)
	public void launchBrowser() throws Exception {

		template.driver = this.driver;  
		template.openengage();

	}
	@Test(priority=2)
	public void entercredentials() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();

	}
	@Test(priority=3)
	public void clickBulkLetterButton() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
	}
	@Test(priority=4)
	public void clickCreateBulkLetterinBatch() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
	}
	@Test(priority=5)
	public void clickLettersBasedOnClient() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();

	}
	@Test(priority=6)
	public void ClickOnContinueButton() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
	}
	@Test(priority=7)
	public void ClickclientIDDropdown() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
	}
	@Test(priority=8)
	public void Clickonclient() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();

	}
	@Test(priority=9)
	public void ClickLoadClientDetails() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
	}

	@Test(priority=10)
	public void ClickTemplate() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
	}

	@Test(priority=11)
	public void selecttemplate() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
	}
	@Test(priority=12)
	public void selectcode() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
	}
	@Test(priority=13)
	public void ClickOnCode() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
	}

	@Test(priority=14)
	public void ClickOnEdit() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
	}
	@Test(priority=15)
	public void ClickOnParagraphQuestions() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
		template.ClickOnParagraphQuestions();
	}


	@Test(priority=16)
	public void Clickonremainingparagraphquestions() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
		template.ClickOnParagraphQuestions();
		template.clickonsubmitbutton();

	}

	@Test(priority=17)
	public void clickonokbuttonandnextbutton() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
		template.ClickOnParagraphQuestions();
		template.clickonsubmitbutton();
		template.clickonokbutton();
		template.clickonnextbutton();

	}

	@Test(priority=18)
	public void clickoncreatebulkbutton() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
		template.ClickOnParagraphQuestions();
		template.clickonsubmitbutton();
		template.clickonokbutton();
		template.clickonnextbutton();
		template.clickoncreatebulkbutton();

	}


	@Test(priority=19)
	public void clickonconfirmyesbutton() throws Exception {

		template.driver = this.driver;  
		template.openengage();
		template.entercredentials();
		template.ClickBulkLetterGeneration();
		template.ClickonBulkLetterinBatch();
		template.ClickOnLettersBasedOnClient();
		template.ClickOnContinueButton();
		template.ClickClientIDDropdown();
		template.EnteringInSearchbox();
		template.ClickOnClient();
		template.clickLoadclientdetails();
		template.clickontemplate();
		template.selecttemplate();
		template.selectcode();
		template.ClickonCode();
		template.ClickonEdit();
		template.ClickOnParagraphQuestions();
		template.clickonsubmitbutton();
		template.clickonokbutton();
		template.clickonnextbutton();
		template.clickoncreatebulkbutton();
		//template.clickonconfirmyesbutton();
		bulk.clickonconfirmyesbutton();

	}
	
	
}
