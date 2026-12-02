import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class endtoend {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\Chrome\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("in");
        Thread.sleep(3000);
        // getting all the elements and put it in list
        List<WebElement> options= driver.findElements(By.cssSelector("li[class='ui-menu-item'] a")); //generic css
        // iterating for elements
        for(WebElement option: options)
        {
        	// checking the matched element
        	if(option.getText().equalsIgnoreCase("India"))
        	{
        		//System.out.println(option.hashCode());
        		option.click();
        		break;
        	}
        }
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_0")).click();
        driver.findElement(By.cssSelector("#ctl00_mainContent_ddl_originStation1_CTXT")).click();
        driver.findElement(By.cssSelector("a[value='BLR']")).click();
        driver.findElement(By.id("ctl00_mainContent_ddl_destinationStation1_CTXT")).click();
        driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
        driver.findElement(By.id("divpaxinfo")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
        for(int i=1;i<5;i++)
        {
        	 driver.findElement(By.cssSelector("#hrefIncAdt")).click();
        	 break;
        }
        for(int j=1;j<3;j++)
        {
        	 driver.findElement(By.cssSelector("#hrefIncChd")).click();
        	 break;
        }
        driver.findElement(By.cssSelector("#ctl00_mainContent_DropDownListCurrency")).click();
        Select dropdown = new Select(null);
        System.out.println("dropdown.selectByIndex(1)");       
//
//	}
	}
}
