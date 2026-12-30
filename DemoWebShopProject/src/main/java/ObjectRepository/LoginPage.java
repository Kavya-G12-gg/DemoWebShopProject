package ObjectRepository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import GenericUtility.Utility;

public class LoginPage {

    WebDriver driver;
    Utility gu;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        gu = new Utility(driver);

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );
    }

    // Login Link
    @FindBy(linkText = "Log in")
    private WebElement loginLink;

    // Email Textbox
    @FindBy(id = "Email")
    private WebElement email;

    // Password Textbox
    @FindBy(id = "Password")
    private WebElement password;

    // Login Button
    @FindBy(xpath = "//input[@value='Log in']")
    private WebElement loginButton;

    // Click Login Link
    public void clickLogin() {

        wait.until(
            ExpectedConditions.elementToBeClickable(loginLink)
        ).click();
    }

    // Enter Email
    public void enterEmail(String mail) {

        wait.until(
            ExpectedConditions.visibilityOf(email)
        );

        email.clear();
        email.sendKeys(mail);
    }

    // Enter Password
    public void enterPassword(String pwd) {

        wait.until(
            ExpectedConditions.visibilityOf(password)
        );

        password.clear();
        password.sendKeys(pwd);
    }

    // Click Login Button
    public void clickLoginButton() {

        wait.until(
            ExpectedConditions.elementToBeClickable(loginButton)
        ).click();
    }

    // Complete Login
    public void loginToApplication(
            String mail, String pwd) {

        clickLogin();

        enterEmail(mail);

        enterPassword(pwd);

        clickLoginButton();
    }
}