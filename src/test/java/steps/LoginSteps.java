package steps;

import driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage = new LoginPage();


    @Given("I am a user of {string}")
    public void iAmAUserOf(String url) {
        loginPage.navigateTo(url);
       // loginPage.continueShopping();
    }

    @When("I log in using invalid credentials")
    public void iLogInUsingInvalidCredentials() {
       loginPage.dismissPopup();
       loginPage.clickSignInButton();
       loginPage.typeMailToEmailField();
       loginPage.clickContinueButton();
    }

    @Then("I should not be logged in")
    public void iShouldNotBeLoggedIn(){
        if (!loginPage.verifyErrormessage()) {
            throw new AssertionError("Error message is not displayed!");
        }
    }

    @Given("I am a user of website {string}")
    public void ıAmAUserOfWebsite(String url) {
        loginPage.navigateTo(url);
    }

    @When("I log in using invalid mobile number")
    public void ıLogInUsingInvalidMobileNumber() {
        loginPage.clickSignInButton();
        loginPage.typeMobileNumberToField();
        loginPage.clickContinueButton();
    }

    @Then("I should not be logged in to website")
    public void ıShouldNotBeLoggedInToWebsite() {
        if (!loginPage.verifyMobileAlertMessage()) {
            throw new AssertionError("Error message is not displayed!");
        }
    }

    @Given("I am a user of this {string} website")
    public void ıAmAUserOfThisWebsite(String url) {
        loginPage.navigateTo(url);
    }

    @When("I log in without any credentials")
    public void ıLogInWithoutAnyCredentials() {
        loginPage.clickSignInButton();
        loginPage.clickContinueButton();
    }

    @Then("I should not be logged in to related website")
    public void ıShouldNotBeLoggedInToRelatedWebsite() {
        if (!loginPage.verifyAlertMessageEmptyField()) {
            throw new AssertionError("Error message is not displayed!");
        }
    }

    @After
    public void closeBrowser() {
        DriverManager.quitBrowser();
    }
}
