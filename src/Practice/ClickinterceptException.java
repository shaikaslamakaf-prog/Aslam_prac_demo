package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickinterceptException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome1\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.co.in/");
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("javascript");
		WebElement searchbutton = driver.findElement(By.xpath("(//input[@type='submit'])[3]"));
		JavascriptExecutor exe= (JavascriptExecutor)driver;
		exe.executeScript("arguments[0].click();", searchbutton);
		

	}

}
