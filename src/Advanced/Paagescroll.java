package Advanced;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Paagescroll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome-new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
		// selenium dont have default methods to scroll page, we can achieve this by using javascript
		// we have below class to write Javascript in selenium
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		// to do scroll inside a table
		js.executeScript("document.querySelector(\".tableFixHead\").scrollTop=5000");
		// to get the path of columns which needs to be sum
		List<WebElement> counts= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum=0;
		for (int i=0; i<counts.size();i++)
		{
			counts.get(i).getText(); // this return type is String and we need Integer to add
			//converting String to int
			sum=sum + Integer.parseInt(counts.get(i).getText());
		}
		System.out.println(sum);
		String price = driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim();
		int total = Integer.parseInt(price); 
		Assert.assertEquals(sum, total);
       
	}

}
