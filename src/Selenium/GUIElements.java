package Selenium;


		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.edge.EdgeDriver;
		import org.openqa.selenium.support.ui.Select;

		public class GUIElements {

			public static void main(String[] args) {
				WebDriver driver = new EdgeDriver();
				driver.get("https://testautomationpractice.blogspot.com/\r\n");
				driver.manage().window().maximize();
				driver.findElement(By.id("name")).sendKeys("VINEETH");
				driver.findElement(By.id("email")).sendKeys("vineeth@gmail.com");
				driver.findElement(By.id("phone")).sendKeys("9989754789");
				driver.findElement(By.id("textarea")).sendKeys("H.no-6-100/2, OmsaiNagarColony, Meerpet, Hyderabad, Telangana");
				driver.findElement(By.name("gender")).click();
				
				//Country
				Select Country = new Select(driver.findElement(By.id("country")));
				
				//value
				Country.selectByValue("india");
				

	}

}
