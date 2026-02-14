package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HooksFinal {
	
	@Given("testing given criteria")
	public void testing_given_criteria() {
		System.out.println("GIVEN");
	}
	
	@When("testing when criteria")
	public void testing_when_criteria() {
		System.out.println("WHEN");
	}
	@Then("testing then criteria")
	public void testing_them_criteria() {
		System.out.println("then");
	}
	

}
