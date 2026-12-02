package Practice;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome135\\chromedriver.exe");
		//here we need to update ur java version, instead of that we are using chrome options
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//driver.close();
//		WebElement selectdp = driver.findElement(By.cssSelector("[id='vehicleType']"));
//		Select dp = new Select(selectdp);
//		dp.selectByIndex(2);
//		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
//		WebElement selectdp1= driver.findElement(By.cssSelector("[id='tyreType']"));
//		selectdp1.click();;
//		Select dp1 = new Select(selectdp1);
//		//dp1.selectByIndex(2);
//		dp1.selectByValue("Roues + pneus hiver");
		
	}	

}
