package com.example;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URL;
import java.nio.file.Paths;
import java.time.Duration;

public class SumWebTest {
    private WebDriver driver;

    @Before
    public void setUp() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");                  // headless in Jenkins
        options.addArguments("--allow-file-access-from-files");  // allow local file
        driver = new ChromeDriver(options); // Selenium Manager will download the driver
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void testSum() throws Exception {
        // Load the bundled sum.html from test resources (no absolute path)
        URL htmlUrl = getClass().getClassLoader().getResource("sum.html");
        String fileUrl = Paths.get(htmlUrl.toURI()).toUri().toString();
        driver.get(fileUrl);

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calc = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.sendKeys("10");
        num2.sendKeys("20");
        calc.click();

        String output = result.getText().trim();
        System.out.println("Output: " + output);
        assertEquals("Sum = 30", output);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
