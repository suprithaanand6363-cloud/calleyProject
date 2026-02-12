package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This Is Home Page of POM Class
 * 
 * @author Sumaiya Fathima
 * @version 11-02-26
 */
public class RegistrationPage {
	@FindBy(xpath = "//input[@id='txtName']")
	private WebElement nameField;
	@FindBy(xpath = "//input[@id='txtEmail']")
	private WebElement emailFiled;
	@FindBy(xpath = "//input[@id='txtPassword']")
	private WebElement passwordFiled;
	@FindBy(xpath = "//input[@id='txt_mobile']")
	private WebElement numberFiled;
//	@FindBy(xpath = "//div[@class='recaptcha-checkbox-border']")
//	private WebElement captchaFiled;
//	@FindBy(xpath = "//input[@id='checkbox-signup']")
//	private WebElement termsFiled;
	@FindBy(xpath = "//input[@id='btnSignUp']")
	private WebElement signUpFiled;
	@FindBy(xpath = "//button[@class='confirm']")
	private WebElement confirmFiled;
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement otpConfirmFiled;
	@FindBy(xpath = "//a[@id='ancPop2']")
	private WebElement activeFreeTrailFiled;
	@FindBy(xpath = "//input[@id='btnteamsplanactive']")
	private WebElement activeFreeTrail1Filed;

	public RegistrationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getNameField() {
		return nameField;
	}

	public WebElement getEmailFiled() {
		return emailFiled;
	}

	public WebElement getPasswordFiled() {
		return passwordFiled;
	}
	
	public WebElement getNumberFiled() {
		return numberFiled;
	}

//	public WebElement getCaptchaFiled() {
//		return captchaFiled;
//	}
//
//	public WebElement getTermsFiled() {
//		return termsFiled;
//	}

	public WebElement getSignUpFiled() {
		return signUpFiled;
	}
	
	public WebElement getConfirmFiled() {
		return confirmFiled;
	}
	
	public WebElement getOtpConfirmFiled() {
		return otpConfirmFiled;
	}
	

	public WebElement getActiveFreeTrailFiled() {
		return activeFreeTrailFiled;
	}

	public WebElement getActiveFreeTrail1Filed() {
		return activeFreeTrail1Filed;
	}

	public void registrationToApplication(String UN,String EM,String PWD) throws Exception {
		getNameField().sendKeys(UN);
		getEmailFiled().sendKeys(EM);
		getPasswordFiled().sendKeys(PWD);
		System.out.println("Please Enter Number Manually");
//		getNumberFiled().sendKeys(String.valueOf(NUM));
		Thread.sleep(10000);
		System.out.println("Please Enter Captcha Manually And Terms And Conditions ");
//		getCaptchaFiled().click();
//		getTermsFiled().click();
		Thread.sleep(10000);
		getSignUpFiled().click();
		Thread.sleep(3000);
		getConfirmFiled().click();
		Thread.sleep(3000);
		System.out.println("Please Enter Your OTP");
		Thread.sleep(12000);
		getOtpConfirmFiled().click();
		getActiveFreeTrailFiled().click();
		getActiveFreeTrail1Filed().click();
		
	}
	
}
