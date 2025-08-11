package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQAshop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		Thread.sleep(3000);
		driver.switchTo().frame(0);
		String email = driver.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		System.out.println(email);
		String defaultPassword = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[1]")).getText();
		System.out.println(defaultPassword);
		
		String defaultConfirmPassword = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[2]")).getText();
		System.out.println(defaultConfirmPassword);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		 WebElement emailTxt= driver.findElement(By.id("email"));
		 emailTxt.sendKeys(email);
		 driver.switchTo().defaultContent();
		 driver.switchTo().frame(0);
		 driver.switchTo().frame(0);
		 driver.switchTo().frame(1);
		 WebElement password = driver.findElement(By.id("password"));
		 password.sendKeys(defaultPassword);
		 driver.switchTo().parentFrame();
		 driver.switchTo().frame(2);
		 
		WebElement confirmPassword = driver.findElement(By.id("confirm"));
		confirmPassword.sendKeys(defaultConfirmPassword);
		//System.out.println();
		
	}

}
