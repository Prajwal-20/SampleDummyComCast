package tekpyramidBasic;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingBrokenLinks {
    @Test
	public void brokenLinksTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.onlinesbi.sbi/");
		
		List<WebElement> allLinks = driver.findElements(By.xpath("//a"));
		System.out.println(allLinks.size());
		
		for(WebElement eachLink:allLinks) {
		String link=	eachLink.getAttribute("href");
			try {
				URL url = new URL(link);
				HttpURLConnection con = (HttpURLConnection) url.openConnection();
				int statusCode = con.getResponseCode();
				if(statusCode>=400) {
					System.out.println(link+" ==> "+statusCode);
				}
			} catch (Exception e) {
				
			}
		}
	}
}
