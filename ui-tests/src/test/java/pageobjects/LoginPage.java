package pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='username']")
    WebElement txtUsername;

    @FindBy(xpath = "//input[@name='password']")
    WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnLogin;

    @FindBy(xpath = "//p[normalize-space()='Invalid credentials']")
    WebElement invalidCredentialsError;

    @FindBy(xpath = "//span[normalize-space()='Required']")
    List<WebElement> requiredErrors;

    public void setUsername(String uname) 
    {
        wait.until(ExpectedConditions.visibilityOf(txtUsername)).clear();
        txtUsername.sendKeys(uname);
    }

    public void setPassword(String pwd) 
    {
        wait.until(ExpectedConditions.visibilityOf(txtPassword)).clear();
        txtPassword.sendKeys(pwd);
    }

    public void clickLogin() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
    }

    public String getInvalidCredentialsMessage() 
    {
        return wait.until(ExpectedConditions.visibilityOf(invalidCredentialsError)).getText().trim();
    }

    public int getRequiredErrorCount() 
    {
        wait.until(ExpectedConditions.visibilityOfAllElements(requiredErrors));
        return requiredErrors.size();
    }
}