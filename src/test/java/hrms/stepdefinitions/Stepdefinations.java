package hrms.stepdefinitions;

import hrms.pages.Baseclass;
import hrms.pages.Login;
import hrms.pages.Logout;
import io.cucumber.java.en.*;

public class Stepdefinations extends Baseclass {

    @Given("user opens the application")
    public void user_opens_the_application() {
        Baseclass.openapplication();
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        Login.loginuser(username, password);
    }

    @Then("user should login successfully")
    public void user_should_login_successfully() {
        System.out.println("Login Test Passed");
    }

    @When("user clicks on logout")
    public void user_clicks_on_logout() {
        Logout.logoutuser();
    }

    @Then("user should logout successfully")
    public void user_should_logout_successfully() {
        System.out.println("Logout Test Passed");
    }

    @Then("user closes the application")
    public void user_closes_the_application() {
        Baseclass.closeapplication();
    }
}
