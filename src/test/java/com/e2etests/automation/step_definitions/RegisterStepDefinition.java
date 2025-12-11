package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.RegisterPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinition {


	private RegisterPage registerPage;

public RegisterStepDefinition() {
	this.registerPage = new RegisterPage();
	
}
	
	
	@Given("Je me connecte sur l application mercury register")
	public void jeMeConnecteSurLApplicationMercuryRegister() {
		registerPage.goToUrl();
		
	}
	@When("Je saisis le firstname {string}")
	public void jeSaisisLeFirstname(String firstname) {
		registerPage.fillFirstName(firstname);
	}
	@When("Je saisis le lastname {string}")
	public void jeSaisisLeLastname(String lastname) {
		registerPage.fillLastName(lastname);
	}
	@When("Je saisis le phone {string}")
	public void jeSaisisLePhone(String phone) {
		registerPage.fillPhone(phone);
	}
	@When("Je saisis l email {string}")
	public void jeSaisisLEmail(String email) {
		registerPage.fillEmail(email);
	}
	@When("Je saisis l adresse {string}")
	public void jeSaisisLAdresse(String adress) {
		registerPage.fillAdress(adress);
	}
	@When("Je saisis le city {string}")
	public void jeSaisisLeCity(String city) {
		registerPage.fillCity(city);
	}
	@When("Je saisis le state {string}")
	public void jeSaisisLeState(String state) {
		registerPage.fillState(state);
	}
	@When("Je saisis le postal code {string}")
	public void jeSaisisLePostalCode(String postalcode) {
		registerPage.fillPostalCode(postalcode);
	}
	@When("Je saisis le country {string}")
	public void jeSaisisLeCountry(String country) {
		registerPage.fillCountry(country);
	}
	@When("Je saisis le username {string}")
	public void jeSaisisLeUserName(String username) {
		registerPage.fillUsername(username);
	}
	
	@When("Je saisis le password {string}")
	public void jeSaisisLePassword(String password) {
		registerPage.fillPasword(password);
	}
	@When("Je saisis le confirm password {string}")
	public void jeSaisisLeConfirmPassword(String confirmpassword) {
	   registerPage.fillConfirmPassword(confirmpassword);
	}
	@When("Je clique sur le bouton envoyer")
	public void jeCliqueSurLeBoutonEnvoyer() {
	   registerPage.clickOnBtnEnvoyer();
	}
	@Then("Je me redirige vers la page registerprofile {string}")
	public void jeMeRedirigeVersLaPageRegisterprofile(String text1) {
		String message1 = RegisterPage.thankYouForregistering.getText();
		   Assert.assertEquals(text1,message1);
	}



}
