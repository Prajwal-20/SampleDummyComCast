package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ksrtc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://ksrtc.in/");
		
		driver.findElement(By.xpath("//span[text()='Select Departure City']")).click();
		driver.findElement(By.xpath("(//div[@class='chosen-drop']/descendant::input[@placeholder='Search Your City Name'])[1]")).sendKeys("bengaluru");
		
		driver.findElement(By.xpath("//ul[@class='chosen-results']/li[@data-option-array-index='76']/em[text()='Bengaluru']")).click();
		driver.findElement(By.id("toCity_chosen")).click();
		driver.findElement(By.xpath("(//div[@class='chosen-drop']/descendant::input[@placeholder='Search Your City Name'])[2]")).sendKeys("tumkur");
		driver.findElement(By.xpath("//em[text()='Tumkur']")).click();
		
		driver.findElement(By.id("departDate")).click();
		for(;;) {
			try {
				driver.findElement(By.xpath("//span[text()='July']/ancestor::div[@class='ui-datepicker-group ui-datepicker-group-first']/descendant::a[text()='21']")).click();
				break;
			} catch (Exception e) {
				// TODO: handle exception
				driver.findElement(By.xpath("//a[@title='Next']/span")).click(); 
			}
		}
	}

}
