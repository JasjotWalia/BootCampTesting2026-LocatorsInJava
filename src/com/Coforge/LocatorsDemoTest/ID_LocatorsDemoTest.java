/*Test case 1: Positive LogIn test
Open page
Type username student into Username field
Type password Password123 into Password field
Push Submit button
Verify new page URL contains practicetestautomation.com/logged-in-successfully/
Verify new page contains expected text ('Congratulations' or 'successfully logged in')
Verify button Log out is displayed on the new page*/

package com.Coforge.LocatorsDemoTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ID_LocatorsDemoTest {
	
	WebDriver driver;
	@Test
	public void ID_Test() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		

		String currentUrl = driver.getCurrentUrl();
		String expectedUrl="https://practicetestautomation.com/logged-in-successfully/";
        if (currentUrl.equals(expectedUrl)) {
            System.out.println("URL matched: Test script passed...");
        } else {
            System.out.println("URL not matched: Test script failed...");
        }
        
        

        String pageText = driver.findElement(By.tagName("body")).getText();
        if (pageText.contains("Congratulations") || pageText.contains("successfully logged in")) {
            System.out.println("Success message found: Test script passed...");
        } else {
            System.out.println("Success message not found: Test script failed...");
        }
        
        
        

        boolean isLogout = driver.findElement(
                By.xpath("//a[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']")).isDisplayed();

        if (isLogout) {
            System.out.println("Log out button is displayed: Test script passed...");
        } else {
            System.out.println("Log out button NOT displayed: Test script failed...");
        }

        
		driver.quit();
	}
}
