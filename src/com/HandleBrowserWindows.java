package com;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath(null)).click();
		
		Set<String> windowIDs = driver.getWindowHandles();
		
		for(String winid : windowIDs)
		{
			String title = driver.switchTo().window(winid).getTitle();		
			System.out.println(title);
			
			if(title.equals("Orage"
			{
				driver.close();			}
		
		
		}

	}

}
