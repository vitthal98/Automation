package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class login_page {
    WebDriver driver;

    public login_page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "formEmail")
    private WebElement userIDinputfield;

    @FindBy(id = "formPassword")
    public WebElement passwordinputfield;

    @FindBy(xpath = "//button[text()='Log In']")
    private WebElement loginbutton;

    @FindBy(className = "passowrd-visible")  
    private WebElement eyeIcon;

    @FindBy(xpath = "//div[contains(text(),'Invalid') or contains(text(),'incorrect')]")
    private WebElement errorMessage;

    // Actions ----> Create a method 
    public void enterUserID(String user) {
        userIDinputfield.clear();
        userIDinputfield.sendKeys(user);
    }

    public void enterPassword(String pass) {
        passwordinputfield.clear();
        passwordinputfield.sendKeys(pass);
    }

    public void clickLogin() {
        loginbutton.click();
    }

    public void togglePasswordVisibility() {
        eyeIcon.click();
    }

    public String getErrorMessage() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (Exception e) {
            return "No error message found";
        }
    }

    public boolean isLoginButtonEnabled() {
        return loginbutton.isEnabled();
    }
}
