package practiceUsingProperties;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Cart {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\CommonData.properties");

		Properties prop = new Properties();
		prop.load(fis);
		String Browser = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PWD = prop.getProperty("password");
		
		// crossBrowser
		
				ChromeOptions opt = new ChromeOptions();
				opt.addArguments("--disable-notifications");
				WebDriver driver = null;
				if (Browser.equals("chrome")) {
					driver = new ChromeDriver(opt);
				} else if (Browser.equals("firefox")) {
					driver = new FirefoxDriver();
				} else if (Browser.equals("edge")) {
					driver = new EdgeDriver();
				} else {
					driver = new ChromeDriver();
				}

				// maximize and wait
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

				// launch app
				driver.get(URL);
				
				//credentials
				driver.findElement(By.id("user-name")).sendKeys(UN);
				driver.findElement(By.id("password")).sendKeys(PWD);
				driver.findElement(By.id("login-button")).click();
				
				WebElement dropdown = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
				Select sel = new Select(dropdown);
				sel.selectByValue("lohi");
				
			

				  List<WebElement> products = driver.findElements(By.xpath("//button[text()='Add to cart']"));
				
				 for(int i=0;i<products.size();i++) {
					 
					//System.out.println(products.get(i).getText()); 
					 products.get(i).click();
					 
					
				 }
			       
				 }
				 
				 
				 
	}


