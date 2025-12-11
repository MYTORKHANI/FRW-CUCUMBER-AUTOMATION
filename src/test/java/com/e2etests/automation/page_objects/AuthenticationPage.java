package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class AuthenticationPage {

	private ConfigFileReader configfilereader;
	
	/** @FindBy **/
	@FindBy(how = How.NAME, using = "userName")
	public static WebElement userName;

	@FindBy(how = How.NAME, using = "password")
	public static WebElement passWord;

	@FindBy(how = How.NAME, using = "submit")
	public static WebElement bTnsubmit;

	@FindBy(how = How.TAG_NAME, using = "h3")
	public static WebElement loginSuccessfullymsg;

	public AuthenticationPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configfilereader = new ConfigFileReader();
	}
	
	/** create methods **/
	
	public void goToUrl() {
		Setup.getDriver().get(configfilereader.getProperties("home.url"));
	}
	
	public void fillUsername(String name) {
		userName.sendKeys(name);
	}

	public void fillPassword(String password) {
		passWord.sendKeys(password);
	}

	public void clickOnBtnSubmit() {
		bTnsubmit.click();
	}
}
