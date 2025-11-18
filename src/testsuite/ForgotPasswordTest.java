package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class ForgotPasswordTest extends BaseTest {

    String baseUrl = "https://opensource-demo.orangehrmlive.com/";

    @Before
    public void browserOpen() {
        //open browser with baseurl
        openBrowser(baseUrl);
    }

    @Test
    public void userShouldNavigateToForgotPasswordPageSuccessfully() {
        //locate and click on forgot password
        driver.findElement(By.xpath("//div[@class='orangehrm-login-forgot']")).click();
        // located and retrieve heading on reset password page
        String resetMessage = driver.findElement(By.xpath("//h6")).getText();
        String expectedMessage = "Reset Password";
        //verify actual and expected heading
        Assert.assertEquals("Message not displayed as per expected", expectedMessage, resetMessage);
        //locate and click on cancel button
        driver.findElement(By.xpath("//button[@type='button']")).click();
        // located and retrieve heading on login page
        String loginMessage = driver.findElement(By.xpath("//h5")).getText();
        String expectedLoginMessage = "Login";
        //verify actual and expected heading
        Assert.assertEquals("Message not displayed as per expected", expectedLoginMessage, loginMessage);
    }

    @After
    public void browserClose() {
        closeBrowser(); // close the browser
    }
}
