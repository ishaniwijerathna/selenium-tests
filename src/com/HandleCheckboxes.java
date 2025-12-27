package com;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	//get(url) - open the url on the browser
	driver.get("https://automationtesting.co.uk/dropdown.html");
	driver.manage().window().maximize();
	
	List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
	
//	for(int i=0; i<checkboxes.size(); i++)
//	{
//		checkboxes.get(i).click();
	
	
	for (WebElement checkbox:checkboxes){
	
		if (!checkbox.isSelected());	{
	        checkbox.click();			
	}

}
    }
}
