package stepDefinitions;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class myStepDefs {
// Background steps
	@Given("Browser is launched")
	public void browser_is_launched()
	{System.out.println("PreCondition - Browser is launched");
	}
	@Given("Application URL is opened")
	public void application_url_is_opened()
	{System.out.println("PreCondition - Application URL is opened");
	}

// Actual Scenario steps
	@Given("User is on Login page")
	public void user_is_on_login_page()
	{System.out.println("STEP 1 - User is on Login page");
	}
	
	@When("User enters username {string} and password {string}")
	public void user_enters_username_and_password(String username, String password)
	{System.out.println("STEP 2 - User enters username " +username+" and password "+password);
	}
	
	@Then("User should be redirected to the homepage")
	public void user_should_be_redirected_to_the_homepage()
	{System.out.println("STEP 3 - User is navigated to the homepage");
	}
	
	// Scenario using Regular Expression - Should start with ^ and end with $
	@Then("^Error message (.+) should be displayed$")
	public void error_message_should_be_displayed(String error) 
	{System.out.println("Error message "+error+" should be displayed");
	}
	
	@When("User enters details")
	public void user_enters_details(List<String> dataTable)
	{System.out.println("First Name: "+dataTable.get(0));
	 System.out.println("Last Name: "+dataTable.get(1));
	 System.out.println("Email: "+dataTable.get(2));
	 System.out.println("Phone: "+dataTable.get(3));
	}
	
	@Then("Message {string} should be displayed")
	public void message_should_be_displayed(String newuser)
	{System.out.println("Message "+newuser+" should be displayed");
	}

	
}
