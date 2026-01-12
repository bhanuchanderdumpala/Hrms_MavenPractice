package hrms.pages;

import org.openqa.selenium.By;

public class Logout extends Baseclass {

    public static void logoutuser() {
        driver.findElement(By.linkText("Logout")).click();
        System.out.println("Clicked on Logout");
    }
}
