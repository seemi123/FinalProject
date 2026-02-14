package allrecipes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ValidateNewsletterSubscriptionButton extends Base {
	
	@Test
	
	public void validateWithValidEmailId() {
		
		driver.findElement(By.xpath("//a[contains(normalize-space(), 'Newsletters')]")).click();
		
		WebDriverWait wait = new WebDriverWait (driver,Duration.ofSeconds(10));
		
	WebElement email =	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"mntl-newsletter_1-2-email\"]")));
		
	 email.sendKeys("seeminasunil@gmail.com");
	 
	WebElement signup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit' and normalize-space()='Sign Up']")));
	
	signup.click();

	
	
	

		
		
		
	}

}
