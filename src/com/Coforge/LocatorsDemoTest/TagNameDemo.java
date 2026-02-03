//Selenium java programs using web elements methods count number of links present in 
//hollandandbarrett web page click fourth link in page
//compare 4th link with clicked link and display the link clicked

package com.Coforge.LocatorsDemoTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']")).click();
		
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		System.out.println("Total links: "+links.size());
		
		for(WebElement ele: links) {
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
			System.out.println(ele.isSelected());
			System.out.println(ele.getTagName());
			
		}
		WebElement ele=links.get(3);
		ele.click();
	}

}
