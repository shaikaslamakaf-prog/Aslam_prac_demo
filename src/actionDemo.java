import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Actions a= new Actions(driver);
		//we need to build so that it is ready to action
		//but it is ready and wont execute untill we need to perform it
		WebElement move = driver.findElement(By.cssSelector("a[id='nav-link-accountList']"));
		a.moveToElement(move).build().perform();
		// to enter text in search bar in upper case normally we hold SHIFT key and type-- below automate
a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("aslam").build().perform();
//to double click action
a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).doubleClick().build().perform();		
// to perform right click action
a.moveToElement(move).contextClick().build().perform();
a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).keyUp(Keys.SHIFT).sendKeys("ASLU").build().perform();

	}

}
