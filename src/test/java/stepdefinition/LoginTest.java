package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	@Given("The website is loaded")
	public void the_website_is_loaded() {
	System.out.println("the website is open");
	}

    @When("user types username and password")
	public void user_types_username_and_password() {
    	System.out.println("the page is open");
    }
    
	@And("click on login button")
	public void click_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("loged");
	}

	
	@Then("page redirects to home pagen")
	public void page_redirects_to_home_pagen() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("the home page is open");
	}
}