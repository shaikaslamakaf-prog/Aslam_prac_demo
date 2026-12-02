package Advanced;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Brokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome-new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
		// to get all the links
		List <WebElement> links= driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();
		for(WebElement link:links)
		{
			String urls= link.getAttribute("href");
			
			HttpURLConnection conn = (HttpURLConnection)new URL(urls).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int status= conn.getResponseCode();
			System.out.println(status);
			a.assertTrue(status<400, "The link with text" +link.getText() +"is broken with code" +status);
//			if(status >400)
//			{
//				System.out.println("The link with text" +link.getText() +"is broken with code" +status);
//				Assert.assertTrue(false);
//			}
		}
		a.assertAll();

	}

}
