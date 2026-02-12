package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(xpath="//input[@id='txtEmailId']")
	private WebElement emailIdTextField;
	@FindBy(xpath="//input[@id='txtPassword']")
	private WebElement passwordTextField;
	@FindBy(xpath="//input[@id='btnLogIn']")
	private WebElement loginBtn;
	@FindBy(xpath="//button[@id='onesignal-slidedown-cancel-button']")
	private WebElement laterBtn;
	@FindBy(xpath="//span[text()='Team']")
	private WebElement teamFiled;
	@FindBy(xpath="//*[@id=\"form1\"]/div[4]/div/div[2]/div[1]/div/div/div[1]/div/div/div[2]/a")
	private WebElement clickHereFiled;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_txt_name']")
	private WebElement nameFiled;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_txt_mobile']")
	private WebElement numberFiled;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_txt_email']")
	private WebElement emailFiled;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_txt_pass']")
	private WebElement passwordFiled;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_btn_submit']")
	private WebElement submitBtn;
	@FindBy(xpath="//button[@class='confirm']")
	private WebElement okBtn;
	
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	
	public WebElement getEmailIdTextField() {
		return emailIdTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getLaterBtn() {
		return laterBtn;
	}


	public WebElement getTeamFiled() {
		return teamFiled;
	}

	public WebElement getClickHereFiled() {
		return clickHereFiled;
	}

	public WebElement getNameFiled() {
		return nameFiled;
	}


	public WebElement getNumberFiled() {
		return numberFiled;
	}


	public WebElement getEmailFiled() {
		return emailFiled;
	}


	public WebElement getPasswordFiled() {
		return passwordFiled;
	}


	public WebElement getSubmitBtn() {
		return submitBtn;
	}


	public WebElement getOkBtn() {
		return okBtn;
	}


	public void loginToApplication(String UN,String PWD) {
		getEmailIdTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginBtn().click();
	}
	public void createAgent(String name,String number,String email,String password) {
		getLaterBtn().click();
		getTeamFiled().click();
		getClickHereFiled().click();
		getNameFiled().sendKeys(name);
		getNumberFiled().sendKeys(number);
		getEmailFiled().sendKeys(email);
		getPasswordFiled().sendKeys(password);
		getSubmitBtn().click();
		getOkBtn().click();
		
	}
}
