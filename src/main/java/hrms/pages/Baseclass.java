package hrms.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class Baseclass {
	
	 // This is a base class for common utilities and setup for the HRMS application tests.
	protected static WebDriver driver;
	
	public static void openapplication() {
		//WebDriver driver ;
		
		driver=new EdgeDriver();
		driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");
		driver.manage().window().maximize();
		driver.getTitle();
		System.out.println("Application Opened Successfully");
		System.out.println(driver.getTitle());
	}
	
	public static void closeapplication() {
		
		
		driver.quit();
		System.out.println("Application closed");
		
	}

}
