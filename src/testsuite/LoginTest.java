package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {
    String baseUrl = "https://opensource-demo.orangehrmlive.com/";

    @Before
    public void browserOpen() {
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {
        //Locate username field and fill it
        driver.findElement(By.name("username")).sendKeys("Admin");
        //Locate password field and fill it
        driver.findElement(By.name("password")).sendKeys("admin123");
        //Locate login button and click on it
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String expectedHeading = "Dashboard";
        String actualHeading = driver.findElement(By.xpath("//h6")).getText();
        //Verify actual and expected message
        Assert.assertEquals("Heading is not as expected", expectedHeading, actualHeading);
    }

    @After
    public void browserClose() {
        closeBrowser();
    }

}
