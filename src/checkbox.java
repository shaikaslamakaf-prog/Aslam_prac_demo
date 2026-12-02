import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class checkbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome1\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		//driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
//		System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).isSelected()); //false
//		driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).click();
//		System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).isSelected()); //true
//		// to count the checkboxes-- first identify locator which is common for all chkboxes
//		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		// by using assetion
		Assert.assertFalse(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).isSelected());
		driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).click(); 
		Assert.assertTrue(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).isSelected());
		System.out.println(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).getText());
	//	Assert.assertEquals(driver.findElement(By.cssSelector("#ctl00_mainContent_chk_friendsandfamily")).getText() , "aslam");
	}

}
