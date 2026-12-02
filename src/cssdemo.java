import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://qadealeradminv2es.izmocars.com/");
		//driver.findElement(By.cssSelector("input[name='loginId']")).sendKeys("shaikaslam");
		//driver.findElement(By.cssSelector("input.textbox")).sendKeys("shaikaslam"); //syntax: tagname.classname (only for className)
		driver.findElement(By.cssSelector(".textbox")).sendKeys("shaikaslam");  //tagName can be skip in any syntax
		//driver.findElement(By.cssSelector("input[name='password']")).sendKeys("aslu");
		//driver.findElement(By.cssSelector("input[name='Submit']")).click();
		//syntax: tagName[attribute*='value']
		//driver.findElement(By.cssSelector("input[name*='pass']")).sendKeys("asl"); //css using regex
          driver.findElement(By.xpath("//input[contains(@name,'pass')]")).sendKeys("as");
	}

}
 