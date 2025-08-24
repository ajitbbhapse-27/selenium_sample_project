package com.org.company;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends BasePage{
	
	public RegisterPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='First Name']")
	private WebElement txtFirstName;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	private WebElement txtSecondName;
	
	@FindBy(xpath = "//input[@placeholder='E-Mail']")
	private WebElement txtEmail;
	
	@FindBy(xpath = "//input[@placeholder='Telephone']")
	private WebElement txtTelephone;
	
	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement txtPassword;
	
	@FindBy(xpath = "//input[@placeholder='Password Confirm']")
	private WebElement txtPasswordConfirm;
	
	@FindBy(xpath = "//input[@name='newsletter']")
	private List<WebElement> rdoNewsLetter;
	
	@FindBy(xpath = "//input[@name='agree']")
	private WebElement chkPrivacyPolicy;
	
	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement btnContinue;
	
	/**
	 * enter the first name
	 * @param name
	 */
	public void enterFirstName(String name) {
		sendKeys(txtFirstName, name);
	}
	
	/**
	 * enter the second name
	 * @param name
	 */
	public void enterSecondName(String name) {
		sendKeys(txtSecondName, name);
	}
	
	/**
	 * enter email address
	 * @param email
	 */
	public void enterEmail(String email) {
		sendKeys(txtEmail, email);
	}
	
	/**
	 * enter telephone
	 * @param telephone
	 */
	public void entertelephone(String telephone) {
		sendKeys(txtTelephone, telephone);
	}
	
	/**
	 * enter password
	 * @param password
	 */
	public void enterPassword(String password) {
		sendKeys(txtPassword, password);
	}
	
	/**
	 * enter confirm password
	 */
	public void enterConfirmPassword(String confirmPassword) {
		sendKeys(txtPasswordConfirm, confirmPassword);
	}
	
	/**
	 * select news letter
	 * @param value
	 */
	public void selectNewsLetter(String value) {
		clickOnRadioButton(rdoNewsLetter,value);
	}
	
	/**
	 * select privacy policy
	 */
	public void clickPrivacyPolicy() {
		click(chkPrivacyPolicy);
	}
	
	/**
	 * click on Continue button
	 */
	public void clickContinue() {
		click(btnContinue);
	}
}
