package Practices;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		//options
		//Option1
		driver.findElement(By.id("vfb-7-1")).click();
		Thread.sleep(1000);
		//Option2
		driver.findElement(By.id("vfb-7-2")).click();
		Thread.sleep(1000);
		//Option3
		driver.findElement(By.id("vfb-7-3")).click();
		Thread.sleep(1000);
		//Select CheckBox
		//CheckBox1
		driver.findElement(By.id("vfb-6-0")).click();
		Thread.sleep(1000);
		//CheckBox2
		driver.findElement(By.id("vfb-6-1")).click();
		Thread.sleep(1000);
		//CheckBox3
		driver.findElement(By.id("vfb-6-2")).click();
		Thread.sleep(1000);
		//Clear CheckBox
		//Checkbox3
		driver.findElement(By.id("vfb-6-2")).click();
		Thread.sleep(1000);
		//Checkbox2
		driver.findElement(By.id("vfb-6-1")).click();
		Thread.sleep(1000);
		//Checkbox1
		driver.findElement(By.id("vfb-6-0")).click();
		
	}

}
