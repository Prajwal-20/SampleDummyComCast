package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Goibibo {
@Test
	public void calendarTest() {
	String exp_monthAndYear="December 2025";
	String date="24";
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.goibibo.com");
		
		driver.findElement(By.xpath("//span[@role='presentation']")).click();
		//driver.findElement(By.xpath("//input[@fdprocessedid='zd5qom']")).sendKeys("bengaluru");
		
		
		
		
	  driver.findElement(By.xpath("//span[text()='Departure']")).click();
	  for(;;) {
	  try {
		driver.findElement(By.xpath("//div[text()='"+exp_monthAndYear+"']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='"+date+"']")).click();
		break;
	} catch (Exception e) {
		
		driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
	}
	  }
		
	}
}
