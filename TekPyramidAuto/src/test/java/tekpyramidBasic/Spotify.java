package tekpyramidBasic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Spotify {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub

		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://open.spotify.com/");
		
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		
		WebElement mailtxt = driver.findElement(By.xpath("//input[@placeholder='Email or username']"));
		mailtxt.sendKeys("lakshmi65437@gmail.com");
		driver.findElement(By.xpath("//span[text()='Continue']")).click();
		Thread.sleep(10000);
		
		driver.findElement(By.xpath("//input[@placeholder='What do you want to play?']")).sendKeys("songs");
		List<WebElement> songList = driver.findElements(By.xpath("(//div[@class='Xo8dgIGCCWjHXWBoKhaV']/descendant::div[@data-testid='top-sentinel']/following-sibling::div[@role='presentation'])[1]"));
		for(WebElement song:songList) {
			System.out.println(song.getText());
		}
		
		
	}

}
