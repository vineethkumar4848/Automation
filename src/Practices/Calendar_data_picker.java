package Practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Calendar_data_picker {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("datepicker")).click();
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));
		
		String Month = driver.findElement(By.className("ui-datepicker-month")).getText();
		String Year = driver.findElement(By.className("ui-datepicker-year")).getText();
		
		while(!(Month.equals("January") && Year.equals("1995")))
		{
			driver.findElement(By.xpath("//a[@data-handler=  'prev']")).click();
			Month = driver.findElement(By.className("ui-datepicker-month")).getText();
			Year = driver.findElement(By.className("ui-datepicker-year")).getText();
			
		}
		driver.findElement(By.xpath("//a[@data-date = \"8\"]")).click();
		
	}

}
