package com;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://automationtesting.co.uk/dropdown.html");
		driver.manage().window().maximize();
		
		WebElement cartype = driver.findElement(By.xpath("//select[@id='cars']"));
		Select car = new Select(cartype);
		
		//select option from the drop down
		//car.selectByVisibleText("BMW"); 
		
		//Sellect by value
		car.selectByValue("Honda");
		
		//Select by index
		//car.selectByIndex(2);
		
		

	}

}
