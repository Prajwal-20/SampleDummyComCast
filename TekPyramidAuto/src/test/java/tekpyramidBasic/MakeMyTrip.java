package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTrip {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.makemytrip.com/");

		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		WebElement from = driver.findElement(By.id("fromCity"));
		;
		from.click();
		driver.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("bengaluru");
		driver.findElement(By.xpath("//span[text()='Bengaluru']")).click();
		driver.findElement(By.id("toCity")).click();
		driver.findElement(By.xpath("//input[@autocomplete='off']")).sendKeys("mumbai");
		driver.findElement(By.xpath("//span[text()='Mumbai']")).click();

//		for (;;) {
//			try {
//				driver.findElement(By.xpath(
//						"//div[text()='July 2025']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='20']"))
//						.click();
//				break;
//			} catch (Exception e) {
//				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
//			}
//		}
		driver.findElement(By.xpath("//span[text()='Return']")).click();
		for (;;) {
			try {
				driver.findElement(By.xpath(
						"//div[text()='August']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='24']"))
						.click();

				break;
			} catch (Exception e) {
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}
		}
		//
		// div[text()='August
		// 2025']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='24']
	}
}
//}
