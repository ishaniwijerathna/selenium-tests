package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {
	
	public static void main(String[] args) {
		
	System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	//get(url) - open the url on the browser
	driver.get("https://www.orangehrm.com/");
	
	//getTitle() - returns title of the page 
	System.out.println(driver.getTitle());
	
	//getCurrentUrl() - returns URL of the page
	System.out.println(driver.getCurrentUrl());
	
	//returns source code of the page
	System.out.println(driver.getPageSource());
	
	WebElement btn = driver.findElement(By.xpath("//button[id='btn_one']"));
	System.out.print(btn.isDisplayed());
	
	
	WebElement btn1 = driver.findElement(By.xpath("//button[id='btn_one']"));
	System.out.print(btn1.isEnabled());
	
	
	WebElement btn2 = driver.findElement(By.xpath("//button[id='btn_one']"));
	System.out.print(btn2.isSelected());
	
	driver.close(); // close current browser
	
	driver.quit(); // close all the browser windows
	

}
}
