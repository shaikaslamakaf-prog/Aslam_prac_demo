package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class JavascriptE1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://adactin.com/HotelApp/index.php"); 
		  //java script declaration 
		  JavascriptExecutor js=(JavascriptExecutor) driver; 
		WebElement w=driver.findElement(By.id("username")); 
		 // js.executeScript("arguments[0].setAttribute('value','Hello')",w); 
		//js.executeScript("arguments[0].setAttribute('name','username';",w);
		w.sendKeys("aslam");
		  WebElement w1=driver.findElement(By.name("login")); 
		js.executeScript("arguments[0].click()",w1); 
		   
		}
	}
