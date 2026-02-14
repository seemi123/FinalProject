package allrecipes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ValidateSubMenus extends Base {
	
	@Test
	public void dinnerMenu() {
		
		WebElement dinnerMenu=driver.findElement(By.xpath("//li[contains(@class,'header-nav')]/a[normalize-space()='Dinners']"));
		
	    Actions actions =new Actions(driver);
	    
	    actions.moveToElement(dinnerMenu).build().perform();
	    
	    WebElement option=driver.findElement(By.xpath("//ul[@class='mntl-header-nav__sublist']//a[normalize-space()='5-Ingredient Dinners']"));
	    
	    option.click();
	    	
		
	}

	
	
	
}
