package Advanced;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calendardemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "E:\\Automation\\Configs\\Drivers\\chrome115\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.path2usa.com/travel-companions");
		// to set month and Date
	   driver.findElement(By.id("travel_date")).click();
	   // to click on month
		 while(!driver.findElement(By.cssSelector("[class='datepicker-days'] [class='datepicker-switch']")).getText().contains("May"))
	   {
		   // click on next button on calendar
		   driver.findElement(By.cssSelector("[class='datepicker-days'] th[class='next']")).click();
	   }
	   List <WebElement> dates= driver.findElements(By.cssSelector(".day"));
	   int count = driver.findElements(By.cssSelector(".day")).size();
	   for (int i=0; i<count;i++)
	   {
		   String text= driver.findElements(By.cssSelector(".day")).get(i).getText();
		   // comparing the get text and actual date to be selected
		   if (text.equalsIgnoreCase("24"))
		   {
			   driver.findElements(By.cssSelector(".day")).get(i).click();
			   break;
		   }
	   }
   
	}

}
