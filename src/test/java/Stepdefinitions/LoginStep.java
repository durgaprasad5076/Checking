package Stepdefinitions;

import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static org.junit.Assert.assertTrue;

public class LoginStep {

    @Given("I open the GitHub login page")
    public void i_open_the_github_login_page() {
        LoginPage.open();
    }

    @Then("the GitHub login page should be displayed")
    public void the_github_login_page_should_be_displayed() {
        assertTrue(
                "GitHub login page is not displayed",
                LoginPage.getTitle().toLowerCase().contains("sign in")
        );
    }

    @Then("the username field should be displayed")
    public void the_username_field_should_be_displayed() {
        assertTrue("Username field is not displayed", LoginPage.isUsernameFieldDisplayed());
    }

    @Then("the password field should be displayed")
    public void the_password_field_should_be_displayed() {
        assertTrue("Password field is not displayed", LoginPage.isPasswordFieldDisplayed());
    }

    @Then("the sign in button should be displayed")
    public void the_sign_in_button_should_be_displayed() {
        assertTrue("Sign in button is not displayed", LoginPage.isSignInButtonDisplayed());
    }
    @Then("the sign in button should be displayed")
    public void the_sign_in_button_should_be_displayedb2() {
        assertTrue("Sign in button is not displayed", LoginPage.isSignInButtonDisplayed());
    }
    @Then("the sign in button should be displayed")
    public void the_sign_in_button_should_be_displayedPrasad() {
        assertTrue("Sign in button is not displayed", LoginPage.isSignInButtonDisplayed());
    }
}