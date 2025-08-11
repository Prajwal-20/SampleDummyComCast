package tekpyramidBasic;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class Scroll {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		
		//switching to frame1
		WebElement frame1 = driver.findElement(By.id("frm1"));
		//wait.until(ExpectedConditions.visibilityOf(frame1));
		driver.switchTo().frame(frame1);
		Thread.sleep(2000);
		
		//selecting dropdown
		WebElement menudrop = driver.findElement(By.id("selectnav2"));
		Select sel = new Select(menudrop);
		sel.selectByVisibleText("Home");
		
		//taking screenshot 1stpage
		TakesScreenshot ts =(TakesScreenshot)driver;
		File srcf = ts.getScreenshotAs(OutputType.FILE);
		File targetf=new File("./Screenshots/frame1.png");
		FileHandler.copy(srcf, targetf);
		driver.switchTo().parentFrame();
		
		//scroll down
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1500);");
		
		//switching to frame2
		WebElement frame2=driver.findElement(By.id("frm2"));
		driver.switchTo().frame(frame2);
		WebElement FN=driver.findElement(By.id("firstName"));
		js.executeScript("arguments[0].value='Prajju';",FN);
		
	//	screenshot 2
		File src = ts.getScreenshotAs(OutputType.FILE);
		File target=new File("./Screenshots/firstname.png");
		FileHandler.copy(src, target);
	}

}
