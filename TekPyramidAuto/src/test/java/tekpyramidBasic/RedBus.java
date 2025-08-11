package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RedBus {
@Test
	public void calenderDateTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/");
		
		WebElement from = driver.findElement(By.xpath("//div[@class='srcDestWrapper___bc5ef1' and @role='button']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",from);
		
		js.executeScript("arguments[0].value='banshankari';",from);
		//driver.findElement(By.xpath("//div[text()='Banashankari, Bangalore']")).click();
	}
}
