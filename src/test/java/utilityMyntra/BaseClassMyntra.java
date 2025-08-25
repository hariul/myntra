package utilityMyntra;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.lang.model.element.Element;
import javax.lang.model.util.Elements;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pomMyntra.pomClass;

public class BaseClassMyntra  {
	
	static WebDriver driver;
	static 	WebElement element;
	

	public static void webdriver(String website) throws InterruptedException {

		//browser setup
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		//window maximize
		//access webPage names
		driver.get(website);
		driver.manage().window().maximize();
		//		WebElement elementCheck = driver.findElement(By.xpath("//div[@id='CardInstanceIxccYlnFzPC94VnydmGTyw']//span[@class='a-size-small a-color-base truncate-2line']"));
		//		boolean b=elementCheck.isDisplayed();
		//		if(b!=true) { 
		//			
		//		WebElement  continueShoppingButton = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		//		//boolean a=	continueShoppingButton.isDisplayed();
		//		//if(a!=true) {
		//			//System.out.println("continue shopping button is not visible");
		//
		//
		//		//} else {
		//		continueShoppingButton.click();
		//		
		//		} else {
		//			System.out.println("continue shopping button is not visible");
		//		
		//		
		//		} 


		//		WebElement element = driver.findElement(By.xpath("(//div[@id='CardInstanceIxccYlnFzPC94VnydmGTyw']//span[@class='a-size-small a-color-base truncate-2line'])[3]"));
		//		
		//		String text = element.getText();
		//		System.out.println(text);
//
//		List<String> list =new ArrayList<>();
//
//		Thread.sleep(3000);
//
//		List<WebElement> elements = driver.findElements(By.xpath("//h2[text()='Min. 50% off | Amazon Brands & more']/..//following::div[@class='a-section a-spacing-none _fluid-quad-image-label-v2_style_imageLabel__3ANSV aok-inline-block aok-align-center']//span\r\n"
//				+ " "));
//		int size = elements.size();
//		System.out.println(size);
//
//		Map <Integer,String> m=new HashMap<>();
//
//
//		for(int i=0;i<elements.size();i++) {
//
//
//		}
//
//
//
//		for(WebElement product : elements) {
//
//			String text = product.getText();
//			//System.out.println("for each  "+text);
//
//			if (text.contains("essentials")) {
//
//				for(char i=0;i<text.length();i++) { 
//					char charAt = text.charAt(2);
//					System.out.println(charAt);
//
//					break;
//				}
//			}
//
//			System.out.println(text);
//
//		}
//
//
//		Set<String> s=new HashSet<>();
//		s.add("haribaskar");
//		s.add("dinesh");
//		s.add("gopinath");
//		s.add("haribaskar");
//		System.out.println(s);
//
//		Map <Integer,String> m1=new HashMap<>();
//		m1.put(1, "haribaskar selvaraj");
//		m1.put(2, "dinesh");
//		m1.put(1, "vinoth");
//		m1.put(3, "haribaskar");
//		System.out.println(m1);


//		List<WebElement> elements2 = driver.findElements(By.xpath("//div[@data-cy='title-recipe']//span[contains(text(), 'GB')]"));
//
//		for (WebElement el : elements2) {
//
//			String text1 = el.getText();
//			
//
//			if(text1.contains("GB")) 
//
//			{	
//				System.out.println("count:"+ text1);
//			}
//
//		}			


		//
		//		Thread.sleep(3000);
		//
		//		List<WebElement> element1 = driver.findElements(By.xpath("//span[contains(text(), 'Best flagship phones on sale')]/ancestor::div[3]//img"));
		//
		//	int size2 = element1.size();
		//		System.out.println("no of images="+size2);
		//		
		//		
		//		for (WebElement element : element1) {
		//			
		//		     String altText = element.getAttribute("alt");
		//		     altText.
		//		     
		//		     
		//		    if (altText != null && altText.length() > 2) {
		//		        char ch = altText.charAt(2); // 3rd character
		//		        System.out.println("Alt Text: " + altText + ", Char at index 2: " + ch);
		//		    }
		//		}
		//		
		//		
		//		for (WebElement element: element1) {
		//			
		//			@Nullable
		//			
		//			String altText = element.getAttribute("alt");
		//			
		//			if(altText != null && altText.equalsIgnoreCase("shop now"))
		//			{
		//				System.out.println("Match found: " +altText);
		//				break;
		//				
		//				
		//			}
		//		}
		//
		//		
		//		

		//		for (WebElement img : element1 )
		//			
		//			
		//		{
		//			System.out.println(img.getAttribute("src"));
		//
		//		}

	
		
		

	}		
	

	public static void javascriptExecuter(String methods, String locators, String text) {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('attributeName', 'attributeValue')", element);
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		
//
//	if(methods.equals("scrollUp")) {
//		
//		js.executeScript("arguments[0].scrollIntoView(true);", element);		
//
//	} else { 
//		
//	
//		if(methods.equals("jsSendkeys")) {
//			
//			js.executeScript("arguments[0].setAttribute('value',"+text+")", locators);
//
//		
//		}	
	}
	
//		JavascriptExecutor js= (JavascriptExecutor) driver;
//		js.executeScript("aruguments[0].scrollIntoView(false);",element);
		
		
		


		public static void frames() {
			
			driver.switchTo().frame(0);
	
	
	
}
	

	public static void main(String[] args) throws InterruptedException {

		webdriver("");
		mobile();
		
//		javascriptExecuter();
//		Thread.sleep(2000, 0);
//driver.close();
//driver.quit();


	}
//	
	public static void alert(String alerttype)  {

		Alert alert=driver.switchTo().alert();
		if(alerttype.equals("SimpleAlert")) {
			alert.accept();
		}
		
  if(alerttype.equals("ConfirmAlert")) {
		alert.dismiss();
	  
	  }		
  
  if(alerttype.equals("promptAlert")) {
	  alert.sendKeys("haribaskar");
		alert.accept();
		
	  
  }
	
		
	}
	
	public static WebElement locator(String locatorValue,String value) {

		
		if(locatorValue.equals("xpath")) {
		
			element = driver.findElement(By.xpath(value));
			
		
			}
		
		else {
			
			if(locatorValue.equals("id")) {
				
				element = driver.findElement(By.id(value));
			
		}
		
		
		return element;
		
		}
		return element;
		
		
	}
	
	
	
		
		
	
	
public static void mobile() throws InterruptedException {
	
	WebElement element = driver.findElement(By.xpath("//div[text()='Best Truewireless Headphones']"));
	
	element.click();
	Thread.sleep(3000);
	
	WebElement element2 = driver.findElement(By.xpath("//a[text()='boAt Airdopes 161/163 with ASAP Charge & 40 HRS Playbac...']"));
	element2.click();
	
	BaseClassMyntra.widowHandlingMethod();
	
	
	
	
	WebElement buynowButton = driver.findElement(By.xpath("//button[text()='Buy Now']"));
	buynowButton.click();
	
	BaseClassMyntra.widowHandlingMethod();
	
	WebElement product2 = driver.findElement(By.xpath("//a[text()='OnePlus Nord Buds 2r True Wireless in Ear Earbuds with ...']"));
	product2.click();
	Thread.sleep(3000);
	driver.navigate().refresh();
	
	driver.switchTo().window(null);
	WebElement buynowButton2 = driver.findElement(By.xpath("//button[text()='Buy Now']"));
	buynowButton2.click();
	
	
	
}

public static void widowHandlingMethod() {
	
	String parentWindow = driver.getWindowHandle();
	Set<String> allWindows=driver.getWindowHandles();
	for(String window:allWindows) {
		
		if(!window.equals(parentWindow)) {
			
			driver.switchTo().window(window);
			System.out.println("switched to new window");
			
			
			
		}
		
		
		
	}
	
	
}



	
}





