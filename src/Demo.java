import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://dealeradminv2es.izmocars.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//System.out.println(driver.getPageSource());
		//driver.get("https:/google.com");
		//driver.navigate().back();
		System.out.println(driver.getClass());		
		driver.navigate().to("https:/google.com"); //it acts same as get method
		driver.navigate().back();
		driver.manage().timeouts().implicitlyWait(200, TimeUnit.SECONDS);
		//driver.close();
	}

}
