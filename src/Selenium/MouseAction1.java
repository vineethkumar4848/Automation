package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseAction1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		// Double click
		Actions Act = new Actions(driver);
		Thread.sleep(5000);
		WebElement Double = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		Thread.sleep(5000);
		Act.doubleClick(Double).perform();
		driver.switchTo().alert().accept();
		

	}

}
