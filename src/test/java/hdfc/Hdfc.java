package hdfc;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilityMyntra.BaseClassMyntra;

public class Hdfc extends BaseClassMyntra {
	 
	
	static WebDriver driver; 
	
	public static void main(String[] args) throws InterruptedException {
		
	BaseClassMyntra.webdriver("https://netbanking.hdfcbank.com/netbanking/");
//	BaseClassMyntra.alert("ConfirmAlert");
	Thread.sleep(3000);
	//BaseClassMyntra.frames();
	//BaseClassMyntra.locator("xpath", "//input[@type='text']").sendKeys("1234567890");
	//BaseClassMyntra.locator("xpath", "//a[text()='CONTINUE']").click();
	BaseClassMyntra.javascriptExecuter("jsSendkeys", "//input[@type='text']", "6538323");
	
	
	
		
	}
	

	
		
		
		
	}
	

