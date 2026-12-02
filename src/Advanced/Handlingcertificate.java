package Advanced;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

public class Handlingcertificate {

	public static void main(String[] args) {
		// ssl certificate
		//first we need to get desired capabilities
		//DesiredCapabilities ch = DesiredCapabilities.chrome();
		// to accept insecurities
	//	ch.acceptInsecureCerts();
		// Another way of accepting
	//	ch.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
	//	ch.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
		
		// Below is for browser
		ChromeOptions c= new ChromeOptions();
	//	c.merge(ch);

		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(c);
		driver.get("https://qawebapp-eu.izmocars.com/login.htm");
	}
 
}
