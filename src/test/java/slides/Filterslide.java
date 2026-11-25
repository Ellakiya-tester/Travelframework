package slides;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Filterslide {

	public WebDriverWait wait;

	private WebDriver driver;

	public Filterslide(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	By sortby = By.id("sort-by");

	By departuretime = By.id("time-morning");

	By bustype = By.id("type-ac");

	By operator = By.id("op-5");

	By fare = By.xpath("//input[@type='range']");

	By seat = By.xpath("(//a[@data-testid='card-select'])[1]");
	
	By seatoption = By.xpath("//button[@title='S5']");

	By Board = By.id("boarding-point");

	By Drop = By.id("dropping-point");

	By proceed = By.id("continue-booking");

	By passengername = By.xpath("//input[@data-testid='pname-1']");

	By age = By.id("page-1");

	By gender = By.id("pgender-1");

	By mobilenumber = By.id("contact-mobile");

	By email = By.xpath("//input[@data-testid='contact-email']");

	By updates = By.id("whatsapp-updates");

	By payment = By.xpath("//label[contains(normalize-space(),'UPI')]");

	By upiaddress = By.id("upi-id");

	By policy = By.id("accept-terms");

	By book = By.xpath("//button[@type='submit']");

	 public void openbuses(
	            String from, String to, String date) {

	        driver.get(
	            "https://jstestingacademy.co.in/qa-apps/travelgo/buses.html"
	            + "?from=" + from
	            + "&to=" + to
	            + "&date=" + date
	        );
	 }

	public void selectsortby(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortby))).selectByVisibleText(text);
	}

	public void clickdeparturetime() {
		wait.until(ExpectedConditions.elementToBeClickable(departuretime)).click();
	}

	public void clickbustype() {
		wait.until(ExpectedConditions.elementToBeClickable(bustype)).click();
	}

	public void clickoperator() {
		wait.until(ExpectedConditions.elementToBeClickable(operator)).click();
	}

	public void movefare(int times) {
		WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(fare));
		for (int i = 0; i < times; i++) {
			slider.sendKeys(Keys.ARROW_LEFT);
		}
	}

	public void clickseat() {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(seat));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}
	
	public void clickseatoption() {
		wait.until(ExpectedConditions.elementToBeClickable(seatoption)).click();
	}

	public void selectBoard(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(Board))).selectByVisibleText(text);
	}

	public void selectDrop(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(Drop))).selectByVisibleText(text);
	}

	public void clickproceed() {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(proceed));
		new Actions(driver).moveToElement(element).click().perform();
	}
	
	public void enterpassengername(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(passengername));
		box.clear();
		box.sendKeys(text);
	}

	public void enterage(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(age));
		box.clear();
		box.sendKeys(text);
	}

	public void Selectgender(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(gender))).selectByVisibleText(text);
	}

	public void entermobilenumber(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(mobilenumber));
		box.clear();
		box.sendKeys(text);
	}

	public void enteremail(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		box.clear();
		box.sendKeys(text);
	}

	public void clickupdates() {
		wait.until(ExpectedConditions.elementToBeClickable(updates)).click();
	}

	public void clickpayment() {
		wait.until(ExpectedConditions.elementToBeClickable(payment)).click();
	}

	public void enterupiaddress(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(upiaddress));
		box.clear();
		box.sendKeys(text);
	}

	public void clickpolicy() {
		wait.until(ExpectedConditions.elementToBeClickable(policy)).click();
	}

	public void clickbook() {
		wait.until(ExpectedConditions.elementToBeClickable(book)).click();
	}
}	