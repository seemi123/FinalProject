package allrecipes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Base {
	
	WebDriver driver ;
	

@BeforeMethod
@Parameters("browser")

public void launchBrowser(String browserName) {
	
	if (browserName.equalsIgnoreCase("chrome")) {
		
		driver = new ChromeDriver ();
		
	}else if(browserName.equalsIgnoreCase("firefox")) {
		
		driver=new FirefoxDriver();
		
	}
	
		
        driver.get("https://www.allrecipes.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.manage().window().maximize();		
		
	}
		
		
@AfterMethod

	public void quitBrowser() {
		
		driver.quit();
	
	
	
}
	
	
	
	
}




