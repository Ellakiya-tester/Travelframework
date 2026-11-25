package tasks;

import begin.Launch;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import slides.Hotelslide;

public class Hoteltask extends Launch {

	Hotelslide hotel;
	
	@Given("user is on hotel list page check-in {string} to {string} check-out {string}")
	public void user_is_on_hotel_list_page_check_in_to_check_out(String checkin, String to, String checkout) {
	   foundapp();
	   hotel = new Hotelslide(driver);
	    hotel.openhotel(checkin, to, checkout);
	}
	@When("user select hotel city {string}")
	public void user_select_hotel_city(String string) {
		hotel.selectcity(string);
	}
	
	@When("user select hotel guests {string}")
	public void user_select_hotel_guests(String string) {
	  hotel.selectguest(string);
	}
	
	@When("user click stay tonight")
	public void user_click_stay_tonight() {
	    hotel.clickstay();
	}
	
	@When("user click search hotels")
	public void user_click_search_hotels() {
	   hotel.clicksearch();
	}
	
	@When("user select hotel sort by {string}")
	public void user_select_hotel_sort_by(String string) {
	   hotel.selectsortby(string);
	}
	
	@When("user click resort property type")
	public void user_click_resort_property_type() {
	    hotel.clickproperty();
	}
	
	@When("user click {int} star rating")
	public void user_click_star_rating(Integer stars) {
	    hotel.clickstar(stars);
	}
	
	@When("user move hotel fare slider left {int} times")
	public void user_move_hotel_fare_slider_left_times(Integer int1) {
	    hotel.moverfare(2);
	}
	
	@When("user click free wifi")
	public void user_click_free_wifi() {
	    hotel.clickwifi();
	}
	
	@When("user click swimming pool")
	public void user_click_swimming_pool() {
	    hotel.clickswimmingpool();
	}
	
	@When("user click parking")
	public void user_click_parking() {
	 hotel.clickparking();    
	}
	
	@When("user click rated hotels")
	public void user_click_rated_hotels() {
	   hotel.clickrating();
	}
	
	@When("user click view rooms")
	public void user_click_view_rooms() {
	   hotel.clickviewrooms();
	}
	
	@When("user click standard room")
	public void user_click_standard_room() {
	    hotel.clickroom();
	}
	
	@When("user enter guest name {string}")
	public void user_enter_guest_name(String string) {
	    hotel.entername(string);
	}
	
	@When("user enter guest age {string}")
	public void user_enter_guest_age(String string) {
	   hotel.enterage(string);
	}
	
	@When("user enter guest email {string}")
	public void user_enter_guest_email(String string) {
	    hotel.enteremail(string);
	}
	
	@When("user enter guest mobile {string}")
	public void user_enter_guest_mobile(String string) {
	   hotel.entermobile(string);
	}
	
	@When("user enter guest city {string}")
	public void user_enter_guest_city(String string) {
	    hotel.enterguestcity(string);
	}
	
	@When("user select guest id proof {string}")
	public void user_select_guest_id_proof(String string) {
	   hotel.selectidproof(string);
	}
	
	@When("user click add breakfast")
	public void user_click_add_breakfast() {
	    hotel.clickaddbreakfast();
	}
	
	@When("user accept policy")
	public void user_accept_policy() {
	    hotel.clickpolicy();
	}
	
	@When("user click confirm stay")
	public void user_click_confirm_stay() {
	    hotel.clickconfrim();
	}
}
