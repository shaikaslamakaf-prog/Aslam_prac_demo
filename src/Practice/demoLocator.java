package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoLocator {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome1\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//input[@class='gLFyf gsfi']")).sendKeys("automation testing");
		Thread.sleep(3000);
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='sbct']"));
		for(WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("automation testing"))
			{
				option.click();
				System.out.println(driver.getCurrentUrl());
				break;
			}
		}
		//driver.close();
	}

}
