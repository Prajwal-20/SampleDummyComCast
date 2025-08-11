package tekpyramidBasic;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight);");
		String parent = driver.getWindowHandle();
		driver.findElement(By.linkText("Facebook")).click();
		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parent);
		for(String id:allIds) {
			driver.switchTo().window(id);
			//Thread.sleep(8000);
			driver.close();
		}
		driver.switchTo().window(parent);
		Thread.sleep(3000);
		driver.quit();
		
	}

}
