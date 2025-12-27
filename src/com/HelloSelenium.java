package com;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class HelloSelenium {

	public static void main(String[] args) {
		
		// Set path to your ChromeDriver
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");

		// Launch browser
		WebDriver driver = new ChromeDriver();
		
		// Open a webpage
        driver.get("https://automationtesting.co.uk/contactForm.html");
        
//        driver.findElement(By.linkText("Contact Us Form Test"));
//
//        System.out.println("Page Title: " + driver.getTitle());
        
        
        //form 
        driver.findElement(By.cssSelector("input[name='first_name']")).sendKeys("Rajitsu");
        
        driver.findElement(By.cssSelector("input[name='last_name']")).sendKeys("Thenna");
        
        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("123@gmail.com");
        
        driver.findElement(By.cssSelector("textarea[name='message']")).sendKeys("Hi -Automation test");
        
//        driver.findElement(By.cssSelector("input[class='contact_button']")).click();
        
        
        

        
     

	}

}
