package Stepdefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class hello {
	
	@Given("On Home Page")
	public void on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("Step1");
	}
	@When("user tries to login with correct credentials")
	public void user_tries_to_login_with_correct_credentials() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Step1");
	}
	@Then("user able to login")
	public void user_able_to_login() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Step1");
	}
	@Then("title should display")
	public void title_should_display() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Step1");
	}

	
	
	
	@Given("On Login Page")
	public void on_login_page() {
		System.out.println("Step2");
	}
	@When("user tries to login with incorrect credentials")
	public void user_tries_to_login_with_incorrect_credentials() {
		System.out.println("Step2");
	}
	@Then("user not able to login")
	public void user_not_able_to_login() {
		System.out.println("Step2");
	}

	@Given("On product Page")
	public void on_product_page() {
		System.out.println("Step3");
	}
	@When("user tries to select product")
	public void user_tries_to_select_product() {
		System.out.println("Step3");
	}
	@Then("user able to select required product")
	public void user_able_to_select_required_product() {
		System.out.println("Step3");
	}
	
	//Background
	
	@Given("On browser page")
	public void on_browser_page() {
	   System.out.println("Hi");
	}
	@When("user tries to type url")
	public void user_tries_to_type_url() {
		System.out.println("Hi");
	}
	@Then("registration window gets open")
	public void registration_window_gets_open() {
		System.out.println("Hi");
	}
	
	
	
	
}
