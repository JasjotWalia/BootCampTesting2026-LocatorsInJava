package com.Coforge.LocatorsDemoTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PartialLinkTextDemo {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkTest() throws InterruptedException {
		driver.get("https://www.hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		driver.findElement(By.partialLinkText("Vitamins")).click();
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		System.out.println("Total number of links in H&B site: "+links.size());

		for(int i=0;i<links.size();i++) {
			System.out.println(links.get(i).getText());
			
			String str=links.get(i).getText();
			String str1="Vitamins";
			if(str==str1) {
				driver.findElement(By.linkText("Vitamins")).click();
			}
		}
	}
	
	@AfterTest 
	public void teardown() {
		driver.quit();
	}
}
