package slides;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Busesslide {

	public WebDriverWait wait;
	
	public Busesslide(WebDriver driver) {
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(40));
	}
	
	By busesmenu= By.id("nav-index");
	
	By fromcity= By.id("from-city");
	
	By tocity= By.id("to-city");
	
	By date= By.xpath("//input[@type='date']");
	
	By button= By.id("search-buses");
	
	By daybutton = By.cssSelector("[data-testid='date-tomorrow']");
	
	
	public void clickbusesmenu() {
		wait.until(ExpectedConditions.elementToBeClickable(busesmenu)).click();
	}
	
	public void selectfromcity(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(fromcity))).selectByVisibleText(text);
	}
	
	public void selecttocity(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(tocity))).selectByVisibleText(text);
	}
	
	public void selectdate(String text) {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(date)).sendKeys(text);
	}
	
	public void clickbutton() {
		wait.until(ExpectedConditions.elementToBeClickable(button)).click();
	}
	
	public void clickdaybutton() {
		wait.until(ExpectedConditions.elementToBeClickable(daybutton)).click();
	}
}
