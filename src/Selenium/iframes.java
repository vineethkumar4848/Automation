package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class iframes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		WebElement frame1 = driver.findElement(By.xpath("/html/frameset/frame[1]"));
		driver.switchTo().frame(frame1);
		driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input")).sendKeys("VINEETH");
		driver.switchTo().defaultContent();
		
		WebElement frame2 = driver.findElement(By.xpath("/html/frameset/frameset/frame[1]"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//*[@id=\"id2\"]/div/input")).sendKeys("VINEETH");
		driver.switchTo().defaultContent();
		
		WebElement frame3 = driver.findElement(By.xpath("//html/frameset/frameset/frame[2]"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.name("mytext3")).sendKeys("VINEETH");
		WebElement iframe = driver.findElement(By.xpath("/html/body/center/iframe"));
		
		driver.switchTo().frame(iframe);
		driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div[1]/div/span/div/div[3]/label/div")).click();
		//driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div[1]/div/span/div/div[3]/div/span/div")).sendKeys("VINEETH");
		driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/div[1]/span/button/div[3]")).click();
		
		WebElement iiframe = driver.findElement(By.xpath("//*[@id=\"ucj-1\"]"));
		driver.switchTo().frame(iiframe);
		driver.findElement(By.xpath("//*[@id=\"ucj-1\"]/ul/li[1]/span[4]")).click();
		//driver.findElement(By.xpath("//*[@id=\"mG61Hd\"]/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div[1]/div/span/div/div[3]/div/span/div/div/div[1]/input")).sendKeys("vineeth");
		driver.switchTo().defaultContent();
		
		WebElement frame4 = driver.findElement(By.xpath("/html/frameset/frameset/frame[3]"));
		driver.switchTo().frame(frame4);
		driver.findElement(By.xpath("//*[@id=\"id4\"]/div/input")).sendKeys("VINEETH");
		driver.switchTo().defaultContent();
		
		WebElement frame5 = driver.findElement(By.xpath("/html/frameset/frame[2]"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("//*[@id=\"id5\"]/div/input")).sendKeys("VINEETH");
		driver.findElement(By.xpath("/html/body/center/a")).click();
		driver.switchTo().defaultContent();
	}
	
}