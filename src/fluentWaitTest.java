 import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class fluentWaitTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome-new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.findElement(By.cssSelector("[id='start'] button")).click();
		//Fluent wait syntax
		Wait<WebDriver> w= new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
		//we dont have predefined functions like explicit wait, we need to build on our own
		// below we are building until.webElement appeared
		WebElement foo = w.until(new Function<WebDriver, WebElement>() {
		     public WebElement apply(WebDriver driver) {
		       if (driver.findElement(By.id("foo")).isDisplayed())
		       {
		    	   return driver.findElement(By.id("foo"));
		       }
		       else
		       {
		    	   return null;
		       }
		     }
		   });
		System.out.println(driver.findElement(By.xpath("//h4[contains(text(),'Hello World!')]")).isDisplayed());

	}

}
