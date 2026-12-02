package Advanced;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Nohardcode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome-new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
		// select chk box -option2
		driver.findElement(By.id("checkBoxOption2")).click();
		String optionvalue= driver.findElement(By.id("checkBoxOption2")).getAttribute("value");
		// select drop down 2
		WebElement w= driver.findElement(By.id("dropdown-class-example"));
		Select dropdown = new Select(w);
		dropdown.selectByValue(optionvalue);
		// enter option2 in text field
		driver.findElement(By.id("name")).sendKeys(optionvalue);
		driver.findElement(By.id("alertbtn")).click();
		// to read option2 from alert pop up
		String text = driver.switchTo().alert().getText();
				System.out.println(text.contains(optionvalue));

	}

}
