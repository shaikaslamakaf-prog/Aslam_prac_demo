import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class dropdowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//System.setProperty("webdriver.chrome.driver", "D:/Study/Configs/Drivers/chrome18/chromedriver.exe");
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome138\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		//need to tell where the drop down is 
		WebElement selectdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));		
		//creating object for select class
		Select dropdown = new Select(selectdropdown);
		//method-1 selecting values by using index
		dropdown.selectByIndex(2);
		// to verify if the text is selected or not
		System.out.println(dropdown.getFirstSelectedOption().getText());
		//method-2 to get the text which is visible
		dropdown.selectByVisibleText("INR");
		//method-3 by using selectByValue here value is attribute value 
		dropdown.selectByValue("USD");
		boolean drp = dropdown.isMultiple();
		System.out.println(drp);
		List<WebElement> dd = dropdown.getOptions();
		for(WebElement dp:dd)
		{
			System.out.println(dp.getAttribute("value"));
		}
		//System.out.println(dropdown.getOptions());
		driver.close();
		}

}
