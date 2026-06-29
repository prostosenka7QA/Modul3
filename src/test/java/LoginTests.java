import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LoginTests {

    WebDriver driver;

    // Відкриває браузер ПЕРЕД кожним тестом
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        System.out.println("Браузер відкрито");
    }

    // Закриває браузер ПІСЛЯ кожного тесту
    @AfterMethod
    public void tearDown() {
        driver.quit();
        System.out.println("Браузер закрито");
    }

    // Тест 1 — перевірка заголовку
    @Test
    public void checkPageTitle() {
        String title = driver.getTitle();

        // Assert — зупиняє тест якщо умова false
        Assert.assertTrue(
                title.contains("Swag Labs"),
                "Title не містить Swag Labs. Фактично: " + title
        );
        System.out.println("Title OK: " + title);

        // SoftAssert — збирає всі помилки і показує в кінці
        SoftAssert soft = new SoftAssert();

        boolean loginExists = driver
                .findElements(By.id("user-name")).size() > 0;
        boolean passExists = driver
                .findElements(By.id("password")).size() > 0;

        soft.assertTrue(loginExists, "Поле логіну не знайдено");
        soft.assertTrue(passExists, "Поле паролю не знайдено");

        soft.assertAll(); // виводить всі помилки разом
    }

    // Тест 2 — введення даних через DataProvider
    @Test(dataProvider = "loginData")
    public void checkLoginInput(String login, String password) {
        System.out.println("Запуск з: " + login + " / " + password);

        driver.findElement(By.id("user-name")).sendKeys(login);
        driver.findElement(By.id("password")).sendKeys(password);

        System.out.println(" Дані введено: " + login + " / " + password);
    }

    // Постачає дані для тесту вище — 3 пари = 3 запуски
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"standard_user",   "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user",    "secret_sauce"}
        };
    }
}