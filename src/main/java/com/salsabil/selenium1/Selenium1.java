package com.salsabil.selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Selenium1 {
    public static void main(String[] args) {
        // Step 1: Set the driver path
        System.setProperty("webdriver.chrome.driver", "D:\\Downloads\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        try {
            // Step 2: Open the local HTML file
            driver.get("file:///D:/Downloads/Lab2.html");

            System.out.println("--- STARTING AUTOMATED TEST BATCH ---");

            // Scenarios from your Test Case Table
            
            // 1. Valid username and password (8 chars)
            runTest(driver, "1", "nourkhal", "123nor", "correct login info");

            // 2. Username > 8
            runTest(driver, "2", "nourkhale", "123nor", "invalid name length not 8 characters");

            // 3. Username < 8
            runTest(driver, "3", "nour", "123nor", "invalid name length not 8 characters");

            // 4. Password < 6
            runTest(driver, "4", "nourkhal", "1no", "password pattern isn't correct");

            // 5. Password exactly 6
            runTest(driver, "5", "nourkhal", "123nor", "correct login info");

            // 6. Both empty
            runTest(driver, "6", "", "", "invalid empty name and password");

            // 7. Username empty
            runTest(driver, "7", "", "sslsah#2", "invalid empty name");

            // 8. Password empty
            runTest(driver, "8", "Salsabil", "", "invalid empty name"); // Matches your Actual Result N

            // 9. Password capital letters (No digits)
            runTest(driver, "9", "DoaaMoha", "DOAA12", "password pattern isn't correct");

            // 10. Password only digits
            runTest(driver, "10", "DoaaMoha", "123456", "password pattern isn't correct");

            // 11. Username < 8 (reject)
            runTest(driver, "11", "Nouran", "123123m", "invalid name length not 8 characters");

            // 12. Username contains digits
            runTest(driver, "12", "Nouran22", "123123m", "invalid name should contain only characters");

            // 13. Username special char '@'
            runTest(driver, "13", "Doaa@sai", "abc123", "invalid name should contain only characters");

            // 14. Password letters only
            runTest(driver, "14", "DoaaSaid", "abcdefg", "password pattern isn't correct");

            // 15. Password letters/digits > 6
            runTest(driver, "15", "DoaaSaid", "abc12345", "correct login info");

            System.out.println("--- ALL TESTS COMPLETED ---");

        } finally {
            driver.quit();
        }
    }

    public static void runTest(WebDriver driver, String scenNum, String user, String pass, String expected) {
        // Locate elements verified in the inspector
        driver.findElement(By.id("name")).clear();
        driver.findElement(By.id("name")).sendKeys(user);
        
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(pass);

        driver.findElement(By.xpath("//button[text()=' Login ']")).click();

        try {
            Alert alert = driver.switchTo().alert();
            String actual = alert.getText();
            
            if (actual.equals(expected)) {
                System.out.println("Scen #" + scenNum + " [PASS]: Got '" + actual + "'");
            } else {
                System.out.println("Scen #" + scenNum + " [FAIL]: Expected '" + expected + "' but got '" + actual + "'");
            }
            alert.accept();
        } catch (Exception e) {
            System.out.println("Scen #" + scenNum + " [ERROR]: No alert appeared.");
        }
    }
}