import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class firefoxbrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       System.setProperty("webdriver.gecko.driver", "D:\\Study\\Configs\\Drivers\\Firefox\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.get("https:www.gmail.com");
		driver.findElement(By.cssSelector("input[name='loginId']")).sendKeys("shaikaslam");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("aslu");
		driver.findElement(By.cssSelector("input[name='Submit']")).click();
	}

}
