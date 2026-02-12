package TestCaseRepo;

import org.testng.annotations.Test;

import genericUtility.BaseClass;

public class FullSetupTest extends BaseClass {
	@Test
	public void LE_001() throws Exception{
		LoginOperation();
		powerImportLeadOperation();
		
	}
	
}
