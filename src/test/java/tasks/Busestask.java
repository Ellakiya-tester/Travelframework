package tasks;

import begin.Launch;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import slides.Busesslide;

public class Busestask extends Launch{

	Busesslide bus;
	
	@Given("user select from where start journey {string}")
	public void user_select_from_where_start_journey(String string) {
	    foundapp();
	    bus = new Busesslide(driver);
		bus.selectfromcity(string);
	}
	
	@When("user select to where journey ended {string}")
	public void user_select_to_where_journey_ended(String string) {
	 bus.selecttocity(string);
	}
	
	@When("user select date")
	public void user_select_date() {
	    bus.selectdate(null);
	}
	
	@When("user click the date button {string}")
	public void user_click_the_date_button(String string) {
	    bus.clickdaybutton();
	}

	@Then("user click the search button {string}")
	public void user_click_the_search_button(String string) {
	    bus.clickbutton();
	}
	
	@After
	public void tearDown() {
	    if (driver != null) {
	        driver.quit();
	    }
	}
}
