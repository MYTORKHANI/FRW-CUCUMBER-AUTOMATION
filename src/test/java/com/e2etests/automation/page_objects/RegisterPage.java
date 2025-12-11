package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;


public class RegisterPage {

	
	
private ConfigFileReader configfilereader;
	
	/** @FindBy **/
	@FindBy(how = How.NAME, using = "firstName")
	public static WebElement firstNAme;

	@FindBy(how = How.NAME, using = "lastName")
	public static WebElement lastNAme;

	@FindBy(how = How.NAME, using = "phone")
	public static WebElement pHone;

	@FindBy(how = How.NAME, using = "userName")
	public static WebElement eMail;
	
	@FindBy(how = How.NAME, using = "address1")
	public static WebElement aDDress;
	
	@FindBy(how = How.NAME, using = "city")
	public static WebElement cIty;
	
	@FindBy(how = How.NAME, using = "state")
	public static WebElement sTate;
	
	@FindBy(how = How.NAME, using = "postalCode")
	public static WebElement postalCOde;
	
	@FindBy(how = How.NAME, using = "country")
	public static WebElement cOuntry;
	
	@FindBy(how = How.NAME, using = "email")
	public static WebElement userNAme;
	
	@FindBy(how = How.NAME, using = "password")
	public static WebElement passWord;
	
	@FindBy(how = How.NAME, using = "confirmPassword")
	public static WebElement confirmPAssword;
	
	@FindBy(how = How.NAME, using = "submit")
	public static WebElement bTnenvoyer;
	
	@FindBy(how = How.XPATH, using ="//tbody/tr[3]/td[1]/p[2]")
public static WebElement thankYouForregistering;
	
	public RegisterPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configfilereader = new ConfigFileReader();
	}
	
	/** create methods **/
	
	public void goToUrl() {
		Setup.getDriver().get(configfilereader.getProperties("register.url"));
	}
	
	public void fillFirstName(String firstname) {
		firstNAme.sendKeys(firstname);
	}

	public void fillLastName(String lastname) {
		lastNAme.sendKeys(lastname);
	}

	public void fillPhone(String phone) {
		pHone.sendKeys(phone);
	}
	
	public void fillEmail(String email) {
		eMail.sendKeys(email);
	}
	
	public void fillAdress(String address) {
		aDDress.sendKeys(address);
	}
	
	public void fillCity(String city) {
		cIty.sendKeys(city);
	}
	public void fillState(String state) {
		sTate.sendKeys(state);
	}
	public void fillPostalCode(String postalcode) {
		postalCOde.sendKeys(postalcode);
	}
	
	public void fillCountry(String country) {
		cOuntry.sendKeys(country);
	}
	
	public void fillUsername(String username) {
		userNAme.sendKeys(username);
	}
	
	public void fillPasword(String password) {
		passWord.sendKeys(password);
	}
	
	public void fillConfirmPassword(String confirmpassword) {
		confirmPAssword.sendKeys(confirmpassword);
	}
	
	
	public void clickOnBtnEnvoyer() {
		bTnenvoyer.click();
	}
}


