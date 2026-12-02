import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class calendar {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Thread.sleep(2000L);
		//System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).isEnabled());
		
		// alternate for isEnabled() get the attribute which is changing with enable/disable here it is 'style'
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style")); //if it is disable opacity=0.5
		driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_0")).click(); 
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style")); //if it is disable opacity=1
		if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
		{
			System.out.println("it is enabled");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("it is disabled");
			Assert.assertTrue(false);
		}

	}

}
