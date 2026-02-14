package allrecipes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginFunctionality extends Base{

	@Test
 public void checkLoginWithValidEmail () {
	
	WebElement LoginButton = driver.findElement(By.className("mntl-utility-nav__sublist-link-text"));
	
	LoginButton.click();
	
	}

	@Test
	public void clickOnLoginEmail() {
		
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
WebElement emailLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Log in with Email')]")));

emailLogin.click();

WebElement enterEmailId = driver.findElement(By.xpath("//input[@id=\"username\"]"));

enterEmailId.sendKeys("sunilmundoly@gmail.com");

WebElement clickOnLoginButton= driver.findElement(By.name("login"));

clickOnLoginButton.click();


	}
	
	
	
}
