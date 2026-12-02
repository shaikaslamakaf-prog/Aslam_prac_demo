package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Multidropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("http://ironspider.ca/forms/dropdowns.htm");
		driver.manage().window().maximize();
		// give knowledge of drop down
		WebElement dropdown = driver.findElement(By.name("coffee2"));
		Select drop= new Select(dropdown);
		List<WebElement> web = drop.getOptions(); 
		for(int i=0;i<web.size();i++){ 
			drop.selectByIndex(i); 
			Thread.sleep(3000); 
			 
			}
		drop.deselectByIndex(1);
		driver.close();
	}

}
