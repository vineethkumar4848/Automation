package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Fileupload {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/\r\n");
		driver.manage().window().maximize();
		
		WebElement SingleFileInput = driver.findElement(By.id("singleFileInput"));
		String Filepath = "C:\\Users\\HP\\Desktop\\Defects in ACE Academy.docx";
		SingleFileInput.sendKeys(Filepath);
		
		WebElement MultipleFileInput = driver.findElement(By.id("multipleFilesInput"));
		String filepath1 = "C:\\Users\\HP\\Desktop\\Defects in ACE Academy.docx";
		String filepath2 = "C:\\Users\\HP\\Desktop\\target Report.xlsx";
		MultipleFileInput.sendKeys(filepath1);
		MultipleFileInput.sendKeys(filepath2);
	}

}
