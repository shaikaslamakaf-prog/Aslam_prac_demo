package Practice;

import java.security.Timestamp;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome1\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//input[@class='gLFyf gsfi']")).sendKeys("qa automation");
		Thread.sleep(3000);
		List<WebElement> options= driver.findElements(By.xpath("//li[@class='sbct'][1]"));
		for(WebElement option:options)
		{
			if (option.getText().equalsIgnoreCase("qa automation"))
			{
				option.click();
				break;
			}
		}
		driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
		driver.findElement(By.xpath("//h3[@class='LC20lb DKV0Md']")).click();
		driver.navigate().back();

	}

}
