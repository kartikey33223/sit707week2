package sit707_week2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;

import java.io.File;

public class SeleniumOperations {

    // ===============================
    // FAST Officeworks Test
    // ===============================
    public static void officeworks_registration_page() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.officeworks.com.au/app/identity/create-account");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, 5);

            // Accept cookies if appears
            try {
                WebElement cookieBtn = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//button[contains(.,'Accept')]")));
                cookieBtn.click();
            } catch (Exception e) {}

            // Fill form quickly
            WebElement firstName = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("firstname")));
            firstName.sendKeys("Kartikey");

            driver.findElement(By.id("lastname")).sendKeys("Sharma");
            driver.findElement(By.id("email")).sendKeys("kartikeytest123@gmail.com");

            // ✅ Strong password (8+ characters)
            driver.findElement(By.id("password")).sendKeys("Test@1234");
            driver.findElement(By.id("confirmPassword")).sendKeys("Test@1234");

            // Screenshot (no need to click slow elements)
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File("officeworks_fast.png"));

            System.out.println("Officeworks test done ✅");

        } catch (Exception e) {
            System.out.println("Error in Officeworks:");
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }

    // ===============================
    // Alternative Website
    // ===============================
    public static void alternative_registration_page() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://demo.guru99.com/test/newtours/register.php");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, 5);

            WebElement firstName = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.name("firstName")));
            firstName.sendKeys("Kartikey");

            driver.findElement(By.name("lastName")).sendKeys("Sharma");
            driver.findElement(By.name("phone")).sendKeys("1234567890");
            driver.findElement(By.id("userName")).sendKeys("kartikey@gmail.com");

            driver.findElement(By.name("address1")).sendKeys("Street 1");
            driver.findElement(By.name("city")).sendKeys("Melbourne");
            driver.findElement(By.name("state")).sendKeys("VIC");
            driver.findElement(By.name("postalCode")).sendKeys("3000");

            driver.findElement(By.name("email")).sendKeys("kartikeyuser");

            // ✅ Strong password here too
            driver.findElement(By.name("password")).sendKeys("Test@1234");
            driver.findElement(By.name("confirmPassword")).sendKeys("Test@1234");

            driver.findElement(By.name("submit")).click();

            // Screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File("alternative_fast.png"));

            System.out.println("Alternative test done ✅");

        } catch (Exception e) {
            System.out.println("Error in Alternative:");
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}