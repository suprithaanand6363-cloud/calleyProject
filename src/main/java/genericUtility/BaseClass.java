package genericUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import pomClass.RegistrationPage;
import pomClass.CSVUploadPage;
import pomClass.LoginPage;

public class BaseClass {
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public WebDriver driver;
	
	@BeforeClass(alwaysRun=true)
	public void browserLaunch()throws Exception{
		driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitlyWait(driver, 20);
		System.out.println("Browser Launch Succesfully");
	}
	public void RegistrationOperation()throws Exception{
		String URL=pUtil.getDataFromREGProperties("url");
		sUtil.accessApplication(driver, URL);
		String UN = pUtil.getDataFromREGProperties("name");
		String EM = pUtil.getDataFromREGProperties("email");
		String PW = pUtil.getDataFromREGProperties("password");
//		String NUM = pUtil.getDataFromProperties("number");
//		long NUMB = Long.parseLong(NUM);

		RegistrationPage reg = new RegistrationPage(driver);
		reg.registrationToApplication(UN, EM, PW);
		System.out.println("Registration Done Sucessfully");
		
	}
	public void LoginOperation()throws Exception{
		String URL=pUtil.getDataFromLGNProperties("url");
		sUtil.accessApplication(driver, URL);
		LoginPage lp = new LoginPage(driver);
		String UN = pUtil.getDataFromLGNProperties("email");
		String PW = pUtil.getDataFromLGNProperties("password");
		lp.loginToApplication(UN,PW);
		String name = eUtil.getSingleCellDataFromExcel("Agent", 2, 0);
		String number = eUtil.getSingleCellDataFromExcel("Agent", 2, 1);
		String email = eUtil.getSingleCellDataFromExcel("Agent", 2, 2);
		String password = eUtil.getSingleCellDataFromExcel("Agent", 2, 3);
		lp.createAgent(name,number,email,password);
	}
	public void powerImportLeadOperation() throws Exception {
		CSVUploadPage cupl=new CSVUploadPage(driver);
		String LN = pUtil.getDataFromLSTProperties("listName");
		String path = pUtil.getDataFromLSTProperties("path");
		cupl.createPowerImportLead(LN, path);
	}
}
