package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Actions act = new Actions(driver);
		WebElement computers= driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]"));
		act.moveToElement(computers).build().perform();
		WebElement desktops=driver.findElement(By.xpath("(//a[contains(text(),'Desktops')])[1]"));
		
		act.moveToElement(desktops).click().build().perform();
		
		
		
		
	}

}
