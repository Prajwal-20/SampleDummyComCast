package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class WebStore {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[@class='niO4u VDgVie SlP8xc'])[1]")).click();
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		 driver.switchTo().frame("app");
		 WebElement webStore = driver.findElement(By.xpath("//div[@jsname='sLJ6md']/descendant::span[text()='Chrome Web Store']"));
		 Actions act = new Actions(driver);
		// act.scrollByAmount(0, 1000).perform();
		 act.moveToElement(webStore).perform();
		 webStore.click();
		
		
	 
	// WebElement frameElement = driver.findElement(By.xpath("//iframe[@role='presentation']"));
	 
	 
	  
	

	}

}
