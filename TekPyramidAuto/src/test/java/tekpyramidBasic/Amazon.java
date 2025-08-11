package tekpyramidBasic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");
		//driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		WebElement searchTxt=driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]"));
		searchTxt.click();
		//Actions act = new Actions(driver);
		//act.moveToElement(searchTxt).click().keyDown(Keys.SHIFT).sendKeys("iphone").keyUp(Keys.SHIFT).sendKeys("15").perform();
		//Thread.sleep(3000);
		searchTxt.sendKeys("iphone15");
		searchTxt.submit();
		

		/*List<WebElement> phoneList = driver.findElements(By.xpath("//div[@role='rowgroup']"));
		for(WebElement phone:phoneList) {
			System.out.println(phone.getText());
			
			} */
		
		
		WebElement iphoneBlue = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']"));
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.scrollToElement(iphoneBlue).click().build().perform();
		}
		
		

	}


