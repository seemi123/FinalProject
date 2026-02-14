package allrecipes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

    public class ValidateSearchButton extends Base{
	
	
@Test
public void validateSearchBar() throws InterruptedException {
	
	

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    By searchLocator = By.id("mntl-search-form--open__search-input");

    // First search
    WebElement searchfield = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchLocator)
    );
    searchfield.sendKeys("Noodles");
    searchfield.sendKeys(Keys.ENTER);

    // Wait for page reload and re-locate element
    searchfield = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchLocator)
    );
    searchfield.clear();

    // Second search
    searchfield.sendKeys("Nood");
    searchfield.sendKeys(Keys.ENTER);

    // Re-locate again after refresh
    searchfield = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchLocator)
    );
    searchfield.clear();
}

	}
	

 

	

