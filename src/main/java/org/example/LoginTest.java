package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {

        // 1. Автоматично знаходить потрібний ChromeDriver
        WebDriverManager.chromedriver().setup();

        // 2. Відкриває Chrome браузер
        WebDriver driver = new ChromeDriver();

        // 3. Відкриває сайт
        driver.get("https://www.saucedemo.com/");

        // 4. Отримує заголовок вкладки браузера
        String title = driver.getTitle();

        // 5. Перевіряємо чи є "Swag Labs" в заголовку
        if (title.contains("Swag Labs")) {
            System.out.println(" ТЕСТ ПРОЙДЕНО! Заголовок: " + title);
        } else {
            System.out.println(" ТЕСТ ПРОВАЛЕНО! Заголовок: " + title);
        }

        // 6. Закриває браузер
        driver.quit();
    }
}

