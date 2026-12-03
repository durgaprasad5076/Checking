
package Stepdefinitions;

import Pages.GitHubLoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import java.util.*;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class GitHubLoginStep {

    @Given("I navigate to GitHub login page")
    public void navigateToGitHubLoginPage() {
        open("https://github.com/login");
    }

    @Then("I check that the login field is visible")
    public void verifyLoginField() {
        $(GitHubLoginPage.loginField)
                .shouldBe(visible);
    }

    @And("I enter username {string}")
    public void enterUsername(String username) throws InterruptedException
    {

        $(GitHubLoginPage.loginField)
                .shouldBe(visible)
                .setValue(username);
        Thread.sleep(3000);
    }

    @Then("I check that the password field is visible")
    public void verifyPasswordField() {
        $(GitHubLoginPage.passwordField)
                .shouldBe(visible);
    }

    @And("I enter password {string}")
    public void enterPassword(String password) throws InterruptedException
    {

        $(GitHubLoginPage.passwordField)
                .shouldBe(visible)
                .setValue(password);
        Thread.sleep(3000);
    }
}
