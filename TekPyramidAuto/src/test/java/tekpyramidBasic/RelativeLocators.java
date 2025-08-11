package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		//search field
		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(By.xpath("//input[@value='Search']"))).sendKeys("mobiles");
		
		//search button
	//	driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(By.xpath("//input[@id='small-searchterms']"))).click();
		
		//above
		driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.xpath("//input[@id='pollanswers-2']"))).click();
		
		//below
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//input[@id='pollanswers-1']"))).click();
		
		//near
		driver.findElement(RelativeLocator.with(By.tagName("input")).near(By.xpath("//input[@id='pollanswers-4']"))).click();
	}

}
