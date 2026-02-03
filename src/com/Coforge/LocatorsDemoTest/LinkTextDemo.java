//Count number of links present in vitamins and supplements and print them in sequence order 

package com.Coforge.LocatorsDemoTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LinkTextDemo {
	WebDriver driver;

	@Test
	public void ID_Test() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		driver.findElement(By.linkText("Vitamins & Supplements")).click();
		
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		System.out.println("Total links: "+links.size());
		for(int i=0;i<links.size();i++) {
			System.out.println(links.get(i).getText());
		}
	}
}