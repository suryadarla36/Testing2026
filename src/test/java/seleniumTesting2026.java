import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class seleniumTesting2026 {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--incognito");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @Test
    public void validateLoginAndTitle() {
        boolean visible = driver.findElement(By.className("inventory_list")).isDisplayed();
        Assert.assertTrue(visible, "Inventory list not displayed after login!");
    }

    @Test
    public void validateProductDetails() {
        SoftAssert softAssert = new SoftAssert();
        String firstItemName = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).getText();
        softAssert.assertEquals(firstItemName, "Sauce Labs Backpack", "Product name is incorrect!");
        softAssert.assertAll();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
