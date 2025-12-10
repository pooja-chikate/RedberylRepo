package testPackage;

import org.testng.annotations.Test;

import elementRepo.LoginPage;
import genericLibrary.BaseTest;

public class ValidSignUpTest extends BaseTest {

    @Test
	public void validSignUpTC()
	{
		LoginPage lp = new LoginPage();
		lp.getCreateNewAccount().click();
		
		
	}

}
