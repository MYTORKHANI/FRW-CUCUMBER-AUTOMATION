package com.e2etests.automation.step_definitions;

import org.junit.Assert;

import com.e2etests.automation.page_objects.AuthenticationPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthenticationStepDefinition {

	

	private AuthenticationPage authenticationPage;

public AuthenticationStepDefinition() {
	this.authenticationPage = new AuthenticationPage();

}
	
	@Given("Je me connecte sur l application mercury")
	public void jeMeConnecteSurLApplicationMercury() {
	    authenticationPage.goToUrl();
	}
	@When("Je saisis le username {string}")
	public void (String name) {
		authenticationPage.fillUsername(name);
	}
	@When("je saisis le password {string}")
	public void jeSaisisLePassword(String password) {
		authenticationPage.fillPassword(password);
	}
	@When("je clique sur le bouton submit")
	public void jeCliqueSurLeBoutonSubmit() {
		authenticationPage.clickOnBtnSubmit();
	}
	
	@Then("je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String text) {
	   String message = AuthenticationPage.loginSuccessfullymsg.getText();
	   Assert.assertEquals(text,message);
	}






}
