package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.DashboardPage;
import pageobjects.LoginPage;
import testbase.BaseClass;

public class LoginTest extends BaseClass {

    @Test(priority = 1)
    public void verifyValidLogin_TC01() {
        LoginPage lp = new LoginPage(driver);
        lp.setUsername(p.getProperty("username"));
        lp.setPassword(p.getProperty("password"));
        lp.clickLogin();

        DashboardPage dp = new DashboardPage(driver);
        Assert.assertTrue(dp.isDashboardDisplayed(), "Dashboard should be displayed after valid login");
        Assert.assertEquals(dp.getDashboardHeaderText(), "Dashboard");
    }

    @Test(priority = 2)
    public void verifyInvalidCredentials_TC03() {
        LoginPage lp = new LoginPage(driver);
        lp.setUsername(p.getProperty("username"));
        lp.setPassword(p.getProperty("invalidPassword"));
        lp.clickLogin();

        Assert.assertEquals(lp.getInvalidCredentialsMessage(), "Invalid credentials");
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test(priority = 3)
    public void verifyBlankCredentials_TC05() {
        LoginPage lp = new LoginPage(driver);
        lp.clickLogin();

        Assert.assertEquals(lp.getRequiredErrorCount(), 2);
    }
}