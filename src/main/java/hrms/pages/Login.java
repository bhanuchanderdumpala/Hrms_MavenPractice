package hrms.pages;
import org.testng.Reporter;
import org.openqa.selenium.By;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login extends Baseclass {
	
	
		static By textbox_loginname = By.name("txtUserName");
		static By textbox_password = By.name("txtPassword");
		static By button_login = By.name("Submit");
		
		public static void loginuser(String username, String password) {
			
			driver.findElement(textbox_loginname).sendKeys(username);
			driver.findElement(textbox_password).sendKeys(password);
			driver.findElement(button_login).click();
			System.out.println("Enter username: " + username);
			System.out.println("Enter password: " + password);
			System.out.println("Click on Login Button");
			System.out.println("Login Successful");
			}
		
	}
	


