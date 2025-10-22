package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {

		@Before
		public void beforeScenario()
		{ System.out.println("This is before hook");}
		
		@After("@Newuser")
		public void afterScenario()
		{ System.out.println("This is after hook - New user specific");}
		



}
