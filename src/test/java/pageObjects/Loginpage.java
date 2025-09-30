package pageObjects;

import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Loginpage 
{
    WebDriver driver;

   Loginpage(WebDriver driver)
   {
	   this.driver=driver;
	   PageFactory.initElements(driver,this);
	   driver.get("https://www.makemytrip.com/");
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
   }
   @Test
   public void fidningURL()
   {
	   
   }
}
