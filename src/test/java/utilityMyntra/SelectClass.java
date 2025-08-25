package utilityMyntra;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectClass {
   static ChromeDriver driver;
   
	public static void webdriver() throws InterruptedException {

		//browser setup
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		//window maximize
		//access webPage names
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();

		
	
	}
	
	public static void select() {
		
		WebElement element = driver.findElement(By.id("searchDropdownBox"));
		
		Select s= new Select(element);
		List<WebElement> options = s.getOptions();
		String string = options.toString();
		System.out.println(string);
		
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		webdriver();
		select();
	}
}
