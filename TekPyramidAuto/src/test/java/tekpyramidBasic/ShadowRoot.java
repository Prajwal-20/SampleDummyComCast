package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowRoot {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Shadow Root Elements']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Shadow Root']")).click();
		Thread.sleep(3000);
		
		//identify shadow host for user name
		SearchContext shadow_H_UN = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		Thread.sleep(3000);
		shadow_H_UN.findElement(By.cssSelector("input[type='text']")).sendKeys("prajju");
		
		//identify shadow host for password
		SearchContext shadow_H_pwd = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		shadow_H_pwd.findElement(By.cssSelector("input[type='text']")).sendKeys("hnp");
		
	}

}
