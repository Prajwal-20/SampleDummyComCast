package tekpyramidBasic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpaths {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		WebElement un = driver.findElement(By.xpath("//input[@placeholder='Password']/parent::div/preceding-sibling::div//input"));
		un.sendKeys("standard_user");
		WebElement pwd = driver.findElement(By.xpath("//input[@placeholder='Username']/parent::div/following-sibling::div//input"));
        pwd.sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).submit();
	}

}
