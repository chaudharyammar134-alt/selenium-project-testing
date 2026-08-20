package com.automation.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginAutomationTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void startBrowser() {

        driver = new ChromeDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        driver.manage().window().maximize();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        );
    }

    @Test
    void validLoginTest() throws InterruptedException {

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        );

        username.sendKeys("Admin");

        driver.findElement(
                By.name("password")
        ).sendKeys("admin123");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")
                )
        ).click();

        boolean dashboardOpened = wait.until(
                ExpectedConditions.urlContains("dashboard")
        );

        assertTrue(dashboardOpened);

        Thread.sleep(5000);
    }
    @Test
    void invalidLoginTest() throws InterruptedException {

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        );

        username.sendKeys("Admin");

        driver.findElement(
                By.name("password")
        ).sendKeys("wrong123");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")
                )
        ).click();

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-alert-content-text")
                )
        );

        System.out.println(
                "Error Message: " + errorMessage.getText()
        );

        assertTrue(
                errorMessage.getText()
                        .contains("Invalid credentials")
        );

        Thread.sleep(5000);
    }
    @AfterEach
    void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }
    }
}