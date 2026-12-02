import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestivedropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome\\chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome18\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("chi");
        Thread.sleep(3000);
        // getting all the elements and put it in list
      List<WebElement> options= driver.findElements(By.cssSelector("li[class='ui-menu-item'] a")); //generic css
       //  List<WebElement> options = driver.findElements(By.xpath("//ul[@id='ui-id-1']//li/a[@id='ui-id-55']"));
        // iterating for elements
        for(WebElement option: options)
        {
        	// checking the matched element
        	if(option.getText().equalsIgnoreCase("China"))
        	{
        		//System.out.println(option.hashCode());
        		option.click();
        		break;
        	}
        }
	}

}
