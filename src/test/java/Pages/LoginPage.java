package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

    // @FindBy — знаходить елемент по локатору
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    // Конструктор — запускається при створенні об'єкта
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Ініціалізує всі @FindBy елементи
        PageFactory.initElements(driver, this);
    }

    // Метод для введення логіну
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    // Метод для введення паролю
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    // Метод для кліку по кнопці Login
    public void clickLogin() {
        loginButton.click();
    }
}