package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;


public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		//For Title
		Select Title = new Select(driver.findElement(By.id("user_title")));
		//Index
		Title.selectByIndex(11);
		Thread.sleep(2000);
		//Value
		Title.selectByValue("Doctor");
		Thread.sleep(2000);
		//Visible Test
		Title.selectByVisibleText("Father");
		//year
		Select Year = new Select(driver.findElement(By.id("user_dateofbirth_1i")));
		//Visible Test
		Year.selectByVisibleText("1940");
		//Month
		Select Month = new Select(driver.findElement(By.name("month")));
		//Index
		Month.selectByIndex(8);
		//Date
		Select Date = new Select(driver.findElement(By.name("date")));
		//Value
		Date.selectByValue("6");
		
		

	}

}
