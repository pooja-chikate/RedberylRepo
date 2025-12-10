package elementRepo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibrary.BaseTest;

public class SignUpPage extends BaseTest {

	@FindBy(name = "firstname")
	private WebElement firstNameTextbox;

	@FindBy(name = "lastname")
	private WebElement lastNameTextbox;

	@FindBy(id = "day")
	private WebElement dayDropdown;

	@FindBy(id = "month")
	private WebElement monthDropdown;

	@FindBy(id = "year")
	private WebElement yearDropdown;

	@FindBy(xpath = "//label[text()='Female']/input")
	private WebElement femaleRadioButton;

	@FindBy(xpath = "//label[text()='Male']/input")
	private WebElement maleRadioButton;

	@FindBy(xpath = "//label[text()='Custom']/input")
	private WebElement customRadioButton;

	@FindBy(xpath = "//input[@aria-label='Mobile number or email address']")
	private WebElement mobileNumberTextBox;
	
	@FindBy(xpath="//input[@aria-label='New password']")
	private WebElement newPasswordTextbox;
	
	@FindBy(name="websubmit")
	private WebElement signUpButton;
	
	@FindBy(linkText = "Already have an account?")
	private WebElement alreadyHaveAnAccountLink;
	
	

	public WebElement getFirstNameTextbox() {
		return firstNameTextbox;
	}



	public WebElement getLastNameTextbox() {
		return lastNameTextbox;
	}



	public WebElement getDayDropdown() {
		return dayDropdown;
	}



	public WebElement getMonthDropdown() {
		return monthDropdown;
	}



	public WebElement getYearDropdown() {
		return yearDropdown;
	}



	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}



	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}



	public WebElement getCustomRadioButton() {
		return customRadioButton;
	}



	public WebElement getMobileNumberTextBox() {
		return mobileNumberTextBox;
	}



	public WebElement getNewPasswordTextbox() {
		return newPasswordTextbox;
	}



	public WebElement getSignUpButton() {
		return signUpButton;
	}



	public WebElement getAlreadyHaveAnAccountLink() {
		return alreadyHaveAnAccountLink;
	}



	public SignUpPage() {
		PageFactory.initElements(driver, this);
	}
}
