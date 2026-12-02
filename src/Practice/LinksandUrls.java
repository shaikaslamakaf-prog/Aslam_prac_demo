package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LinksandUrls {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		List<WebElement> allinks = driver.findElements(By.tagName("a"));
		System.out.println(allinks.size());
		for (WebElement link : allinks) {
			String linkText = link.getText();
			System.out.println(linkText);
			String linkUrl = link.getAttribute("href");
			// System.out.println("URL is:" +linkUrl);
		}
		// System.out.println();
		driver.close();
	}

}
