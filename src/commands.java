import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class commands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://dealeradminv2es.izmocars.com/");
		System.out.println(driver.findElement(By.name("loginId")).isDisplayed());//will return true
		System.out.println(driver.findElement(By.name("loginId")).getSize().getHeight());
		WebElement pd= driver.findElement(By.name("forgotPW"));
		System.out.println(pd.isDisplayed()); //will return false bcoz element is hidden
		System.out.println(pd.isSelected());
		System.out.println(pd.isEnabled());
		
		
	}

}
