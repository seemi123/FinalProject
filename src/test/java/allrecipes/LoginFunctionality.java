package allrecipes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginFunctionality extends Base {
	
	@Test
	public void clickLoginButton () {
		
	WebDriverWait wait = new WebDriverWait (driver,Duration.ofSeconds(10));
	
	WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.className("mntl-utility-nav__sublist-link-text")));

	loginButton.click();
	
	}
	@Test
	public void clickOnLoginEmail() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
				
		WebElement emailLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Log in with Email')]")));

		emailLogin.click();
		
		
		WebElement enterEmailId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"username\"]")));

		enterEmailId.sendKeys("sunilmundoly@gmail.com");

		WebElement clickOnLoginButton= wait.until(ExpectedConditions.elementToBeClickable(By.name("login")));

		clickOnLoginButton.click();

	}
	

	
}
	

	
