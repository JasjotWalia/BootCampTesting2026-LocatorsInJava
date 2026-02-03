/*Test case 2: Negative username test
Open page
Type username incorrectUser into Username field
Type password Password123 into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your username is invalid!*/


package com.Coforge.NegativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NegativeTestCases {
	WebDriver driver;
	@Test
	public void ID_Test() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("incorrectUser");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		

		boolean isError = driver.findElement(By.id("error")).isDisplayed();
        if (isError) {
            System.out.println("Error message is displayed: Test script passed...");
        } else {
            System.out.println("Error message is NOT displayed: Test script failed...");
        }
        
        

        String expectedErrorText = "Your username is invalid!";
        String actualErrorText = driver.findElement(By.id("error")).getText();

        if (actualErrorText.equals(expectedErrorText)) {
            System.out.println("Error text matched: Test script passed...");
        } else {
            System.out.println("Error text NOT matched: Test script failed...");
            System.out.println("Expected: " + expectedErrorText);
            System.out.println("Actual  : " + actualErrorText);
        }
        
        driver.quit();

	}
}
