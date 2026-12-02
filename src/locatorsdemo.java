import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class locatorsdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.gmail.com");
		//driver.get("https://facebook.com");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector(".whsOnd.zHQkBf")).sendKeys("aslu");
		//driver.findElement(By.cssSelector("#email")).sendKeys("aslam");;
	//	driver.findElement(By.name("loginId")).sendKeys("shaikaslamm");
    	//driver.findElement(By.name("password")).sendKeys("aslu");
//        driver.findElement(By.linkText("¿Olvidó su contraseña o Nombre Usuario??")).click();
		
//		driver.findElement(By.className("textbox")).sendKeys("aslam"); //same class name for login and password, it enters for only first element
//		driver.findElement(By.className("textbox")).sendKeys("aslam");
    //	driver.findElement(By.name("Submit")).click();
    //	System.out.println(driver.findElement(By.cssSelector("div.contentmain")).getText());
		driver.close();
	}
	}

