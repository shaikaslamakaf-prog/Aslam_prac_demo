package Advanced;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ekart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D://softwares//Drivers//chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String[] kartlist = {"Cucumber", "Beetroot", "Tomato"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		List<WebElement> items= driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<items.size();i++)
		{
			String[] name= items.get(i).getText().split("-");
			String formattedname= name[0].trim();
			// need to Tomato - 1 Kg to Tomato			
			// need to get items list
			// change arry to arraylist
			List al = Arrays.asList(kartlist);
			if(al.contains(formattedname))
			{
				driver.findElements(By.xpath("//button[@type='button']")).get(i).click();
				
			}
		}

	}

}
