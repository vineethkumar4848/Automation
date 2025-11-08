package Practices;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Insurence {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.manage().window().minimize();
		Thread.sleep(1000);
		driver.manage().window().maximize();
		//Title
		Select Title = new Select(driver.findElement(By.id("user_title")));
		//Index
		Title.selectByIndex(9);
		Thread.sleep(1000);
		//Value
		Title.selectByValue("Father");
		Thread.sleep(1000);
		//Visible Text
		Title.selectByVisibleText("Duke");
		Thread.sleep(1000);
		//Index
		Title.selectByIndex(6);
		Thread.sleep(1000);
		//Value
		Title.selectByValue("Captain");
		Thread.sleep(1000);
		//Visible text
		Title.selectByVisibleText("Doctor");
		Thread.sleep(1000);
		//Index
		Title.selectByIndex(3);
		Thread.sleep(1000);
		//Value
		Title.selectByValue("Miss");
		Thread.sleep(1000);
		//Visible Text
		Title.selectByVisibleText("Mrs");
		Thread.sleep(1000);
		//Index
		Title.selectByIndex(0);
		Thread.sleep(1000);
		//First name
		driver.findElement(By.id("user_firstname")).sendKeys("VINEETH");
		Thread.sleep(1000);
		//Surname
		driver.findElement(By.id("user_surname")).sendKeys("KUMAR");
		Thread.sleep(1000);
		//Phone
		driver.findElement(By.name("phone")).sendKeys("9876543210");
		Thread.sleep(1000);
		//Date of Birth
		Select Year = new Select(driver.findElement(By.name("year")));
		//year
		Year.selectByValue("1995");
		Thread.sleep(1000);
		//Date of Birth
		Select Month = new Select(driver.findElement(By.id("user_dateofbirth_2i")));
		//Month
		Month.selectByValue("1");
		Thread.sleep(1000);
		//Date of Birth
		Select Date = new Select(driver.findElement(By.id("user_dateofbirth_3i")));
		//Date
		Date.selectByValue("8");
		
		//Licence Period
		Select Licence = new Select(driver.findElement(By.id("licencetype_t")));
		Licence.selectByValue("5");
		Thread.sleep(1000);
		// 
	}

}
