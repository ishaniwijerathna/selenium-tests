package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommand {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
			
			System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
			
			WebDriver driver = new ChromeDriver();
			
			//get(url) - open the url on the browser
			driver.navigate().to("https://www.orangehrm.com/");
			driver.navigate().to("https://automationtesting.co.uk/");
			
			
			driver.navigate().back();
			System.out.println(driver.getCurrentUrl());
			
			driver.navigate().forward();
			System.out.println(driver.getCurrentUrl());
			
			driver.navigate().refresh();
	}

}
