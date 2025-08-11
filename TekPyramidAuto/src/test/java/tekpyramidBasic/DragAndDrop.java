package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.dhtmlgoodies.com/packages/dhtml-suite-for-applications/demos/demo-drag-drop-3.html");
		Actions act = new Actions(driver);
		WebElement source=driver.findElement(By.id("box3"));
		
		WebElement target=driver.findElement(By.id("box103"));
		act.dragAndDrop(source, target).build().perform();
		
		WebElement seoul = driver.findElement(By.id("box5"));
		WebElement southKorea = driver.findElement(By.id("box105"));
		act.clickAndHold(seoul).moveToElement(southKorea).click().build().perform();
		
	}

}
