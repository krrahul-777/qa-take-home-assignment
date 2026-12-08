package pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h6[normalize-space()='Dashboard']")
    WebElement labelDashboardHeader;

    public boolean isDashboardDisplayed() 
    {
        try {
            return wait.until(ExpectedConditions.visibilityOf(labelDashboardHeader)).isDisplayed();
        } 
        catch (Exception e) {
            return false;
        }
    }

    public String getDashboardHeaderText() 
    {
        return wait.until(ExpectedConditions.visibilityOf(labelDashboardHeader)).getText().trim();
    }
}