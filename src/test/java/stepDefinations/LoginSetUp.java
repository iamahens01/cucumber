package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSetUp {

	
	@Given("user is on the home screen")
	public void user_is_on_the_home_screen() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Given A");
	}
	@Given("account is already created")
	public void account_is_already_created() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Given B");
	}
	@When("correct username is entered")
	public void correct_username_is_entered() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("When A");
	}
	@When("correct password is entered")
	public void correct_password_is_entered() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("When B");
	}
	@Then("user is successfully logged in")
	public void user_is_successfully_logged_in() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Then");	}
}
