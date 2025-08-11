package tekpyramidBasic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CarDekho {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.cardekho.com/");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500).perform();
		List<WebElement> carDetails = driver.findElements(By.xpath("//a[text()='MG Cyberster']|//a[text()='MG Cyberster']/ancestor::div[@class='gsc_col-xs-12 holder truncate']/descendant::div[@class='price']|//a[text()='Mahindra BE 6']|//a[text()='Mahindra BE 6']/ancestor::div[@class='gsc_col-xs-12 holder truncate']/descendant::div[@class='price']|//a[text()='MG Windsor EV']|//a[text()='MG Windsor EV']/ancestor::div[@class='gsc_col-xs-12 holder truncate']/descendant::div[@class='price']"));
		 System.out.println(carDetails.size());
	  for(int i=0;i<carDetails.size();i++)
		  System.out.println(carDetails.get(i).getText());
	
	//	}
		
		
	}

}
