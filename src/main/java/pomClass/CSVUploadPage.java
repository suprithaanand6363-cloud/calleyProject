package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * 
 */
public class CSVUploadPage {
	@FindBy(xpath="//span[text()='Call List ']")
	private WebElement callListField;
	@FindBy(xpath="//*[@id=\"form1\"]/div[4]/div/div[2]/div[1]/div/div/div[1]/div/div/div[2]/a")
	private WebElement PowerImport;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_txtlistname']")
	private WebElement listNameField;
	@FindBy(xpath="//button[@title='Please select an agent']")
	private WebElement selectAgentField;
	@FindBy(xpath="//input[@value='all']")
	private WebElement selectAllField;
	@FindBy(xpath="//div[@id='Upload_Nmbr']")
	private WebElement chooseFileField;
	@FindBy(xpath="//p[@id='btnUp']")
	private WebElement uploadFileField;
	@FindBy(xpath="//button[@class='confirm']")
	private WebElement okBtn;
	@FindBy(xpath="//select[@id='ddlbelongto_1']")
	private WebElement DD1;
	@FindBy(xpath="//select[@id='ddlbelongto_2']")
	private WebElement DD2;
	@FindBy(xpath="//select[@id='ddlbelongto_3']")
	private WebElement DD3;
	@FindBy(xpath="//select[@id='ddlbelongto_4']")
	private WebElement DD4;
	@FindBy(xpath="//input[@id='ContentPlaceHolder1_btnUpload']")
	private WebElement importDataBtn;
	@FindBy(xpath="//button[@class='confirm']")
	private WebElement FinalOkBtn;
	
	public CSVUploadPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getCallListField() {
		return callListField;
	}

	public WebElement getPowerImport() {
		return PowerImport;
	}

	public WebElement getListNameField() {
		return listNameField;
	}

	public WebElement getSelectAgentField() {
		return selectAgentField;
	}

	public WebElement getSelectAllField() {
		return selectAllField;
	}

	public WebElement getChooseFileField() {
		return chooseFileField;
	}

	public WebElement getUploadFileField() {
		return uploadFileField;
	}

	public WebElement getOkBtn() {
		return okBtn;
	}

	public WebElement getImportDataBtn() {
		return importDataBtn;
	}

	public WebElement getFinalOkBtn() {
		return FinalOkBtn;
	}

	public void createPowerImportLead(String LN,String path) throws Exception {
		getCallListField().click();
		getPowerImport().click();
		getListNameField().sendKeys(LN);
		getSelectAgentField().click();
		getSelectAllField().click();
		getChooseFileField().click();
		SeleniumUtility sUtil = new SeleniumUtility();
		sUtil.handlingFileUpload(path);
		Thread.sleep(1000);
		getUploadFileField().click();
		Thread.sleep(2000);
		getOkBtn().click();
		sUtil.selectOptionByValue(DD1, "FirstName");
		sUtil.selectOptionByValue(DD2, "Phone");
		sUtil.selectOptionByValue(DD3, "Email");
		sUtil.selectOptionByValue(DD4, "Notes");
		getImportDataBtn().click();
		getFinalOkBtn().click();
	}
	
}
