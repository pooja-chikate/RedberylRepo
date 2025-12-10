package elementRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibrary.BaseTest;

public class LoginPage extends BaseTest
{
	@FindBy(id = "email")
	private WebElement emailTextBox;
	
	@FindBy(id = "pass")
	private WebElement passwordTextBox;
	
	@FindBy(name = "login")
	private WebElement loginButton;
	
	@FindBy(linkText = "Forgot password?")
	private WebElement forgotPasswordLink;
	
	@FindBy(linkText = "Create new account")
	private WebElement createNewAccount;
		
	public WebElement getEmailTextBox() {
		return emailTextBox;
	}

	public WebElement getPasswordTextBox() {
		return passwordTextBox;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public WebElement getForgotPasswordLink() {
		return forgotPasswordLink;
	}
	

	public WebElement getCreateNewAccount() {
		return createNewAccount;
	}

	public LoginPage() {
		PageFactory.initElements(driver,this);
	}
}
