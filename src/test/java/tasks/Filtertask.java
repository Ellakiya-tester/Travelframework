package tasks;

import begin.Launch;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import slides.Filterslide;

public class Filtertask extends Launch {

	Filterslide filter;

	@Given("user is on bus list page from {string} to {string}")
	public void user_is_on_bus_list_page_from_to(String from, String to) {
		foundapp();
		filter = new Filterslide(driver);
		String date = java.time.LocalDate.now().plusDays(1).toString();
		filter.openbuses(from, to, date);
	    }
	
	@When("user select bus sort by {string}")
	public void user_select_bus_sort_by(String string) {
		filter.selectsortby(string);
	}

	@When("user click morning departure time")
	public void user_click_morning_departure_time() {
		filter.clickdeparturetime();
	}

	@When("user click AC bus type")
	public void user_click_ac_bus_type() {
		filter.clickbustype();
	}

	@When("user click operator")
	public void user_click_operator() {
		filter.clickoperator();
	}

	@When("user move bus fare slider left {int} times")
	public void user_move_bus_fare_slider_left_times(int times) {
		filter.movefare(times);
	}
	
	@When("user click view seats")
	public void user_click_view_seats() {
	    filter.clickseat();
	}
	
	@When("user click seat")
	public void user_click_seat() {
	    filter.clickseatoption();
	}
	
	@When("user select boarding point {string}")
	public void user_select_boarding_point(String string) {
	    filter.selectBoard(string);
	}
	
	@When("user select dropping point {string}")
	public void user_select_dropping_point(String string) {
	   filter.selectDrop(string);
	}
	
	@When("user click continue booking")
	public void user_click_continue_booking() {
	    filter.clickproceed();
	}
	
	@When("user enter passenger name {string}")
	public void user_enter_passenger_name(String string) {
	 filter.enterpassengername(string);
	}
	
	@When("user enter passenger age {string}")
	public void user_enter_passenger_age(String string) {
	   filter.enterage(string);
	}
	
	@When("user select passenger gender {string}")
	public void user_select_passenger_gender(String string) {
	   filter.Selectgender(string);
	}
	
	@When("user enter contact mobile {string}")
	public void user_enter_contact_mobile(String string) {
	  filter.entermobilenumber(string);
	}
	
	@When("user enter contact email {string}")
	public void user_enter_contact_email(String string) {
	  filter.enteremail(string);
	}
	
	@When("user select whatsapp updates")
	public void user_select_whatsapp_updates() {
	   filter.clickupdates();
	}
	
	@When("user click UPI payment")
	public void user_click_upi_payment() {
		filter.clickpayment();
	}
	
	@When("user enter UPI id {string}")
	public void user_enter_upi_id(String string) {
	    filter.enterupiaddress(string);
	}
	
	@When("user accept terms")
	public void user_accept_terms() {
	   filter.clickpolicy();
	}
	
	@When("user click book")
	public void user_click_book() {
	 filter.clickbook();
	}
	
}
