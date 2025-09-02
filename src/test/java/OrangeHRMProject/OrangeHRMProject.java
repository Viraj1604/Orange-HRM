package OrangeHRMProject;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHRMProject {
    public WebDriver driver;
    public WebDriverWait wait;

    @BeforeTest
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test(priority = 1)
    public void loginTest() {
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Explicit wait for Dashboard page to load
        wait.until(ExpectedConditions.titleIs("OrangeHRM"));
        String pageTitle = driver.getTitle();
        Assert.assertEquals("OrangeHRM", pageTitle);
    }

    @Test(priority = 2)
    public void addEmployee() {
        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        driver.findElement(By.xpath("//a[text()='Add Employee']")).click();

        driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Alex");
        driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("Dsouza");
   
        // Replace Thread.sleep with explicit wait for Save button to be clickable
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
        saveButton.click();

        // Wait until "Personal Details" heading is visible
        WebElement confirmationElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Personal Details']")));
        String confirmationMessage = confirmationElement.getText();

        if (confirmationMessage.contains("Personal Details")) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee!");
        }

        logout();
        Assert.assertEquals("Personal Details", confirmationMessage);
    }

    public void logout() {
        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
        
        // Explicit wait for Logout link to be clickable
        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Logout']")));
        logoutLink.click();

        // Wait until login page is visible again
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
    }

    @AfterTest
    public void tearDown() {
        driver.close();
        driver.quit();
    }
}

