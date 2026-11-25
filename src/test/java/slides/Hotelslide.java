package slides;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hotelslide {

	private WebDriver driver;
	
	public WebDriverWait wait;
	
	public Hotelslide(WebDriver driver) {
	    this.driver = driver;
	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	
	 public void openhotel(
	            String datein, String to, String dateout) {

	        driver.get(
	            "https://jstestingacademy.co.in/qa-apps/travelgo/hotels.html"
	            + "?checkin=" + datein
	            + "&to=" + to
	            + "&checkout=" + dateout
	        );
	 }
	 
	 By city= By.id("hotel-city");
	 
	 By guest= By.id("hotel-guests");
	 
	 By stay= By.id("stay-tonight");
	 
	 By search= By.id("search-hotels");
	 
	 By sortby= By.id("hotel-sort");
	 
	 By property= By.xpath("//input[@data-testid='kind-resort']");
	 
	// By star= By.id("star-5");
	 
	 By price= By.xpath("//input[@type='range']");
	 
	 By wifi= By.xpath("//input[@value='Free WiFi']");
	 
	 By swimmingpool= By.xpath("//input[@value='Swimming pool']");
	 
	 By parking= By.xpath("//input[@value='Parking']");
	 
	 By rating= By.id("rated-hotels");
	 
	 By viewrooms= By.xpath("//a[@href='hotel.html?id=H010']");
	 
	 By room= By.xpath("//button[@data-testid='room-select-standard']");
	 
	 By name= By.id("guest-name");
	 
	 By age= By.id("guest-age");
	 
	 By email= By.id("guest-email");
	 
	 By mobile= By.xpath("//input[@data-testid='guest-mobile']");
	 
	 By guestcity= By.id("guest-city");
	 
	 By idproof= By.id("guest-id");
	 
	 By addbreakfast= By.id("add-breakfast");
	 
	 By policy= By.id("guest-terms");
	 
	 By confrim= By.id("confirm-stay");
	 

	 public void selectcity(String text) {
		 new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(city))).selectByVisibleText(text);
	 }
	 
	 public void selectguest(String text) {
		 new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(guest))).selectByVisibleText(text);
	 }
	 
	 public void clickstay() {
		 wait.until(ExpectedConditions.elementToBeClickable(stay)).click();
	 }
	 
	 public void clicksearch() {
		 wait.until(ExpectedConditions.elementToBeClickable(search)).click();
	 }
	 
	 public void selectsortby(String text) {
		 new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortby))).selectByVisibleText(text);
	 }
	 
	 public void clickproperty() {
		 wait.until(ExpectedConditions.elementToBeClickable(property)).click();
	 }
	 
	 public void clickstar(int stars) {
	     wait.until(ExpectedConditions.elementToBeClickable(By.id("star-" + stars))).click();
	 }
	 
	 public void moverfare(int times) {
		 WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(price));
		  for(int i=0; i < times; i++) {
			  slider.sendKeys(Keys.ARROW_LEFT);
		  }
	 }

	 public void clickwifi() {
		 wait.until(ExpectedConditions.elementToBeClickable(wifi)).click();
	 }
	 
	 public void clickswimmingpool() {
		 wait.until(ExpectedConditions.elementToBeClickable(swimmingpool)).click();
	 }
	 
	 public void clickparking() {
		 wait.until(ExpectedConditions.elementToBeClickable(parking)).click();
	 }
	 
	 public void clickrating() {
		 wait.until(ExpectedConditions.elementToBeClickable(rating)).click();
	 }
	 
	 public void clickviewrooms() {
		    WebElement el = wait.until(ExpectedConditions.elementToBeClickable(viewrooms));
		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});", el);
		    el.click();
		}
	 
	 public void clickroom() {
		 wait.until(ExpectedConditions.elementToBeClickable(room)).click();
	 }
	 
	 public void entername(String text) {
		 WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(name));
		 box.clear();
		 box.sendKeys(text);
	 }
	 
	 public void enterage(String text) {
		 WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(age));
		 box.clear();
		 box.sendKeys(text);
	 }
	 
	 public void enteremail(String text) {
		 WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		 box.clear();
		 box.sendKeys(text);
	 }
	 
	 public void entermobile(String text) {
		 WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(mobile));
		 box.clear();
		 box.sendKeys(text);
	 }
	 
	 public void enterguestcity(String text) {
		 WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(guestcity));
		 box.clear();
		 box.sendKeys(text);
	 }
	 
	 public void selectidproof(String text) {
		 new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(idproof))).selectByVisibleText(text);
	 }
	 
	 public void clickaddbreakfast() {
		 wait.until(ExpectedConditions.elementToBeClickable(addbreakfast)).click();
	 }
	 
	 public void clickpolicy() {
		 wait.until(ExpectedConditions.elementToBeClickable(policy)).click();
	 }
	 
	 public void clickconfrim() {
		 wait.until(ExpectedConditions.elementToBeClickable(confrim)).click();
	 }
}
