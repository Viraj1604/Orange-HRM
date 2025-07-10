package OrangeHRMProject;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHRMProject {
	public WebDriver driver;
	@BeforeTest
	public void setup() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority=1)
	public void loginTest()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	    String pageTitle=driver.getTitle();
	    
	   /* if(pageTitle.equals("OrangeHRM")) {
	    	System.out.println("Login Successful");
	    } else {
	    	System.out.println("Login Failed");
	    }
	}*/
	    Assert.assertEquals("OrangeHRM", pageTitle);
	}
	
	@Test(priority=2)
	public void addEmployee() throws InterruptedException  {
	
		driver.findElement(By.xpath("//span[text()='PIM']")).click();   
		driver.findElement(By.xpath("//a[text()='Add Employee']")).click(); 
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Sanskruti");     
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Patil");    
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();   
		String confirmationMessage = driver.findElement(By.xpath("//h6[normalize-space()='Personal Details']")).getText();


		if (confirmationMessage.contains("Personal Details")) {
			System.out.println("Employee added successfully!");
		} else {
			System.out.println("Failed to add employee!");
		}

		logout();
		Assert.assertEquals("Personal Details", confirmationMessage);

	}	
	
	public void logout() throws InterruptedException   {
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		Thread.sleep(1000);
	}
	
	@AfterTest
	public void tearDown()
	{
	    driver.close();
		driver.quit();
	}
}
