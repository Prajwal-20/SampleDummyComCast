package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Iframe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		WebElement frame1 = driver.findElement(By.id("frm1"));
		wait.until(ExpectedConditions.visibilityOf(frame1));
		driver.switchTo().frame(frame1);
		WebElement menudrop = driver.findElement(By.id("selectnav2"));
		Select sel = new Select(menudrop);
		sel.selectByVisibleText("Home");
		driver.switchTo().parentFrame();
		WebElement frame2=driver.findElement(By.id("frm2"));
		driver.switchTo().frame(frame2);
		JavascriptExecutor js =(JavascriptExecutor)driver;
		WebElement FN=driver.findElement(By.id("firstName"));
//		Actions act = new Actions(driver);
//		act.scrollToElement(FN);
		js.executeScript("window.scrollBy(0,1000);");
	  js.executeScript("arguments[0].value='Prajju';",FN);
		
		
	}

}
