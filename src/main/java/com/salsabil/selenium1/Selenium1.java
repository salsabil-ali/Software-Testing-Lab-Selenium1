package com.salsabil.selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Selenium1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "D:\\Downloads\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        try {
            driver.get("file:///D:/Downloads/Lab2.html");
            System.out.println("--- STARTING RETEST PHASE (FIXED VERSION) ---");

            // Scenarios 1-3
            runTest(driver, "1", "nourkhal", "123nor", "correct login info");
            runTest(driver, "2", "nourkhale", "123nor", "invalid name length not 8 characters");
            runTest(driver, "3", "nour", "123nor", "invalid name length not 8 characters");
            
            // Scenario 4: Now should pass if Lab2.html is saved with the length check [cite: 19, 30]
            runTest(driver, "4", "nourkhal", "1no", "password pattern isn't correct");
            
            // Scenario 5
            runTest(driver, "5", "nourkhal", "123nor", "correct login info");

            // Scenario 6-8: FIXED DATA - Use empty strings "" instead of spaces " " 
            // This ensures JavaScript length === 0 triggers correctly [cite: 27, 38]
            runTest(driver, "6", "", "", "invalid empty name and password");
            runTest(driver, "7", "", "sslsah#2", "invalid empty name");
            runTest(driver, "8", "Salsabil", "", "invalid empty password");

            // Scenario 9: Uppercase allowed [cite: 32]
            runTest(driver, "9", "DoaaMoha", "DOAA12", "correct login info");

            // Scenarios 10-15
            runTest(driver, "10", "DoaaMoha", "123456", "password pattern isn't correct");
            runTest(driver, "11", "Nouran", "123123m", "invalid name length not 8 characters");
            runTest(driver, "12", "Nouran22", "123123m", "invalid name should contain only characters");
            runTest(driver, "13", "Doaa@sai", "abc123", "invalid name should contain only characters");
            runTest(driver, "14", "DoaaSaid", "abcdefg", "password pattern isn't correct");
            runTest(driver, "15", "DoaaSaid", "abc12345", "correct login info");

            System.out.println("--- RETEST PHASE COMPLETED ---");

        } finally {
            driver.quit();
        }
    }

    public static void runTest(WebDriver driver, String scenNum, String user, String pass, String expected) {
        try {
            // Wait for elements to be interactable to prevent UnhandledAlertException
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            
            driver.findElement(By.id("name")).clear();
            driver.findElement(By.id("name")).sendKeys(user);
            
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(pass);

            driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();

            // Wait for the alert to appear
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String actual = alert.getText();
            
            if (actual.equals(expected)) {
                System.out.println("Scen #" + scenNum + " [PASS]: Got '" + actual + "'");
            } else {
                System.out.println("Scen #" + scenNum + " [FAIL]: Expected '" + expected + "' but got '" + actual + "'");
            }
            alert.accept();
        } catch (Exception e) {
            System.out.println("Scen #" + scenNum + " [ERROR]: " + e.getMessage());
            // If an alert was left open by a failure, try to close it so next tests can run
            try { driver.switchTo().alert().accept(); } catch (Exception ignored) {}
        }
    }
}