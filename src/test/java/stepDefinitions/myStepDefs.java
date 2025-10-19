package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class myStepDefs {

	
	@Given("User is on Login page")
	public void user_is_on_login_page()
	{System.out.println("STEP 1 - User is on Login page");
	}
	
	@When("User enters valid username and password")
	public void user_enters_valid_username_and_password()
	{System.out.println("STEP 2 - User enters valid username and password -2");
	}
	
	@Then("User should be redirected to the homepage")
	public void user_should_be_redirected_to_the_homepage()
	{System.out.println("STEP 3 - User is navigated to the homepage -3");
	}
	
}
