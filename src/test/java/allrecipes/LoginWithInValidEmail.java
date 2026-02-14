package allrecipes;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginWithInValidEmail extends Base {
	
	@Test
	 public void checkLoginWithInValidEmail () {
			
			WebElement LoginButton = driver.findElement(By.className("mntl-utility-nav__sublist-link-text"));
			
			LoginButton.click();
			
	 }
	@Test
	public void clickOnLoginEmail() {
		
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
WebElement emailLogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Log in with Email')]")));

emailLogin.click();

WebElement enterEmailId = driver.findElement(By.xpath("//input[@id=\"username\"]"));

enterEmailId.sendKeys("sun@gmail");

WebElement clickOnLoginButton= driver.findElement(By.name("login"));

clickOnLoginButton.click();

TakesScreenshot ts = (TakesScreenshot)driver;
File sourcefile = ts.getScreenshotAs(OutputType.FILE);

File path = new File ("C:\\Users\\Seemi\\eclipse-workspace\\mainproject.com\\Screenshots\\page.png");

sourcefile.renameTo(path);


	}
	
}
