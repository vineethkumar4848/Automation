package Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Instagram {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("vineeth__chinthalapally");
		driver.findElement(By.name("password")).sendKeys("Vinee@112233");
		driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]/button")).click();
		
		
		

	}

}
