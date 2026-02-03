package com.Coforge.LocatorsDemoTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LinkTestCaseStudy_nopCommerce {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void nopcommerce() throws InterruptedException {
		driver.navigate().to("https://www.nopcommerce.com/en?srsltid=AfmBOoomnF0ae3TaAyoMiEYyNrAizhje7IhvjYKBEP-trEoc-Tpkz-YE");
		Thread.sleep(5000);
		
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		System.out.println("Total links: "+links.size());
		for(WebElement ele:links) {
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
			System.out.println(ele.isSelected());
			System.out.println(ele.getTagName());
			System.out.println("=================================================");
		}
	}
	@AfterTest 
	public void teardown() {
		driver.quit();
	}
}
