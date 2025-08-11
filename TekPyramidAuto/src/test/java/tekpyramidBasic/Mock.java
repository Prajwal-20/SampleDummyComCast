package tekpyramidBasic;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Mock {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Actions act = new Actions(driver);
		WebElement computers = driver.findElement(By.xpath("(//a[contains(text(),'Computers')])[1]"));
		act.moveToElement(computers).perform();
		driver.findElement(By.xpath("//a[contains(text(),'Desktops')]")).click();
		driver.findElement(By.xpath("(//div[@class='item-box'])[1]//input")).click();
		driver.findElement(By.id("add-to-cart-button-72")).click();
		driver.findElement(By.partialLinkText("Notebooks")).click();
		driver.findElement(By.xpath("//img[@alt='Picture of 14.1-inch Laptop']")).click();
		driver.findElement(By.id("add-to-cart-button-31")).click();
		driver.findElement(By.partialLinkText("Books")).click();
		driver.findElement(By.xpath("//img[@alt='Picture of Computing and Internet']")).click();
		driver.findElement(By.id("add-to-cart-button-13")).click();
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		TakesScreenshot ts =(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File target = new File("./Screenshots/cart.png");
		FileHandler.copy(src, target);
		
		driver.quit();
		
		//driver.findElement(By.xpath("(//div[@class='item-box'])[2]//input")).click();
		//driver.findElement(By.xpath("(//div[@class='item-box'])[3]//input")).click();
		
		
	}

}
