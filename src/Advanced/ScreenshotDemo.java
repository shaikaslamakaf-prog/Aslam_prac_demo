package Advanced;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\Study\\Configs\\Drivers\\chrome-new\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://qawebapp-eu.izmocars.com/");
		// Need to driver obj to screen shot obj
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//to copy screen shot to our system, method called Fileutils
		// if we dont have package then download it and add to project --https://commons.apache.org/proper/commons-io
		FileUtils.copyFile(src, new File("D:\\Study\\Output//screen.png"));

	}

}
