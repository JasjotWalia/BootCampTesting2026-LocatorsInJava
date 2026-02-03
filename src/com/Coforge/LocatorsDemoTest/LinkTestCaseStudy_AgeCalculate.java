package com.Coforge.LocatorsDemoTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LinkTestCaseStudy_AgeCalculate {

	WebDriver driver;

	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Test
	public void ageCalculator() throws InterruptedException {
		driver.navigate().to("https://www.easycalculation.com/index.php");
		Thread.sleep(3000);

		driver.findElement(By.linkText("Age Calculator")).click();
		Thread.sleep(3000);

		List<WebElement> links = driver.findElements(By.tagName("a"));
		List<WebElement> images = driver.findElements(By.tagName("img"));

		System.out.println("Total links: " + links.size());
		System.out.println("Total images: " + images.size());
		System.out.println("=================================================");

		System.out.println("Printing first 10 links:");
		int linkLimit = 10;
		for (int i = 0; i < linkLimit; i++) {
			WebElement l = links.get(i);
			System.out.println(l.getAttribute("href"));

		}
		System.out.println("=================================================");

		System.out.println("Printing first 5 images:");
		int imgLimit = 5;
		for (int i = 0; i < imgLimit; i++) {
			WebElement img = images.get(i);
			System.out.println(img.getAttribute("src"));
		}

		System.out.println("=================================================");

		WebElement day = driver.findElement(By.id("i21"));
		day.click();
		day.sendKeys("10");

		WebElement month = driver.findElement(By.id("i22"));
		month.click();
		month.sendKeys("11");

		WebElement year = driver.findElement(By.id("i23"));
		year.click();
		year.sendKeys("2004");

		WebElement submit = driver.findElement(By.xpath("//input[@name='but']"));
		submit.click();

		String age = driver.findElement(By.id("r1")).getAttribute("value");

		String days = driver.findElement(By.id("r4")).getAttribute("value");

		String hours = driver.findElement(By.id("r3")).getAttribute("value");

		String minutes = driver.findElement(By.id("r2")).getAttribute("value");

		System.out.println("Your Age is: " + age);
		System.out.println("Your Age in Days: " + days);
		System.out.println("Your Age in Hours: " + hours);
		System.out.println("Your Age in Minutes: " + minutes);

		System.out.println("============================================");



	}

	@AfterTest
	public void teardown() {
		WebElement resetButton = driver.findElement(By.xpath("//input[@value='Reset']"));
		resetButton.click();
		driver.quit();
	}
}
