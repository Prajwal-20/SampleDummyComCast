package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class DoubleClickAndRightClick {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions act = new Actions(driver);
		WebElement dbclick= driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(dbclick).build().perform();
		
		driver.switchTo().alert().accept();
		
		WebElement rightClick = driver.findElement(By.xpath("//span[text()='right click me']"));
		act.contextClick(rightClick).build().perform();
		
		WebElement copybtn = driver.findElement(By.xpath("//span[text()='Copy']"));
		act.moveToElement(copybtn).click().build().perform();
	}

}
