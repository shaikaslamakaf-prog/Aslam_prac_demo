import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class myTags {
	
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String e = driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_originStation1_CTXT']")).getAttribute("name");
		String e1 = driver.findElement(By.xpath("//span[@class='text-label']")).getText();
		System.out.println("Vaue is:" +e);
		System.out.println("Value is:" +e1);
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("aslam");
		String s = driver.findElement(By.xpath("//input[@id='autosuggest']")).getDomAttribute("placeholder");
		System.out.println(s);
		driver.close();
		
	}

}
