import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests {

    WebDriver driver;
    LoginPage loginPage; // об'єкт нашої сторінки

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Створюємо об'єкт LoginPage
        loginPage = new LoginPage(driver);
        System.out.println("Браузер відкрито");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
        System.out.println("Браузер закрито");
    }

    @Test
    public void checkPageTitle() {
        String title = driver.getTitle();
        Assert.assertTrue(
                title.contains("Swag Labs"),
                "Title не містить Swag Labs"
        );
        System.out.println("Title OK: " + title);
    }

    @Test(dataProvider = "loginData")
    public void checkLoginInput(String login, String password) {
        System.out.println("Запуск з: " + login + " / " + password);

        // Використовуємо методи LoginPage замість прямих локаторів
        loginPage.enterUsername(login);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        System.out.println("Дії виконано через POM");
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"standard_user",   "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user",    "secret_sauce"}
        };
    }
}