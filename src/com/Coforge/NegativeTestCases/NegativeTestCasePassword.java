/*Open page
Type username student into Username field
Type password incorrectPassword into Password field
Push Submit button
Verify error message is displayed
Verify error message text is Your password is invalid!*/



package com.Coforge.NegativeTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NegativeTestCasePassword {
	WebDriver driver;
	@Test
	public void Password_Test() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("incorrectPassword");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		

		boolean isError = driver.findElement(By.id("error")).isDisplayed();
        if (isError) {
            System.out.println("Error message is displayed: Test script passed...");
        } else {
            System.out.println("Error message is NOT displayed: Test script failed...");
        }
        
        

        String expectedErrorText = "Your password is invalid!";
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
