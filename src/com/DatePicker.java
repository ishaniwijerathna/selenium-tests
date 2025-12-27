package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://automationtesting.co.uk/datepicker.html");
		driver.manage().window().maximize();
		
		//driver.switchTo().frame(0);
		
		//driver.findElement(By.xpath("//input[@id='basicDate']")).sendKeys("October, 09 2025 12:00");
		
		
		//select month & year
		static void selectfutureDate(WebDriver driver, String month,String year)
		{
			while(true)
			{
				String currectMonth=driver.findElement(By.xpath("")).getText();
				String currectYear=driver.findElement(By.xpath("")).getText();
				
				if(currentMonth.equals(month) && currentYear.equals(year))
				{
					break;
				}
				driver.findElement(By.xpath("")).click();
			}
			
			List<WebElement> allDates= driver.findElements(By.xpath(""))
					
					for (WebElement)
		}
		

	}

}
