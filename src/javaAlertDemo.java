import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaAlertDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "Aslam";
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Arru");
		driver.findElement(By.cssSelector("[id='alertbtn']")).click();
		System.out.println(driver.switchTo().alert().toString());
		System.out.println(driver.switchTo().alert().getText());
		// to read the alert msg on pop up
		driver.switchTo().alert().accept();
		
		// here context is switching from browser to Alert

		// To click on the second option
		driver.findElement(By.cssSelector("[id='confirmbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().dismiss();
		// to click on second/negative option

	}

}
