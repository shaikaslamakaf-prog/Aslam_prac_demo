package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class newTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		char c = 61;
//		System.out.println(c);
//		int a=12__3_4;
//		System.out.println(a);
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome1\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.google.com/");

	}

}
