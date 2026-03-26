package stepsDefinition;

import constants.TimeOutConstants;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.PageFactory;
import pages.abstracts.HomePage;
import pages.abstracts.LoginPage;

public class LoginSteps {

    HomePage homePage = PageFactory.getHomePage();
    LoginPage loginPage = PageFactory.getLoginPage();

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        homePage.getNavigationBar().clickMainMenu();
        if(homePage.getNavigationBar().isLogoutDisplayed(TimeOutConstants.SHORT_TIMEOUT)) {
            homePage.getNavigationBar().clickLogOut(true);
        }
        if(!loginPage.isPageLoaded()) {
            homePage.getNavigationBar().navigateToLoginPage();
        }
    }

    @When("the user logins with username {string} and password {string}")
    public void the_user_logins_with_username_and_password(String username, String password) {
        loginPage.enterAccount(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    @Then("the user should be redirected to Catalog page")
    public void the_user_should_be_redirected_to_catalog_page() {
        String recordedTitle = homePage.getTitle();
        Assert.assertEquals(recordedTitle, "Products", "Products title not display");
    }

    @Then("validation error message {string} displays")
    public void validationErrorMessageDisplays(String msg) {
        // TO-DO
    }
}
