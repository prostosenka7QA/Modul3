package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Д39: Перевірка заголовку
        String title = driver.getTitle();
        if (title.contains("Swag Labs")) {
            System.out.println(" Title OK: " + title);
        } else {
            System.out.println(" Title FAIL: " + title);
        }

        // Д310: Пошук по ID
        // By.id шукає елемент з атрибутом id="user-name"
        try {
            WebElement username = driver.findElement(By.id("user-name"));
            System.out.println(" ID — поле Username знайдено");
        } catch (Exception e) {
            System.out.println(" ID — не знайдено: " + e.getMessage());
        }

        // Пошук по ClassName
        // By.className шукає елемент з class="login_logo"
        try {
            WebElement logo = driver.findElement(By.className("login_logo"));
            System.out.println(" ClassName — логотип знайдено");
        } catch (Exception e) {
            System.out.println(" ClassName — не знайдено: " + e.getMessage());
        }

        // Пошук по XPath
        // XPath — шлях до елементу в HTML
        try {
            WebElement password = driver.findElement(
                    By.xpath("//input[@name='password']")
            );
            System.out.println(" XPath — поле Password знайдено");
        } catch (Exception e) {
            System.out.println(" XPath — не знайдено: " + e.getMessage());
        }

        // Пошук по CSS Selector
        // CSS Selector — як стилі CSS
        try {
            WebElement loginBtn = driver.findElement(
                    By.cssSelector("input.btn_action")
            );
            System.out.println(" CSS Selector — кнопка Login знайдена");
        } catch (Exception e) {
            System.out.println(" CSS Selector — не знайдено: " + e.getMessage());
        }

        driver.quit();
    }
}