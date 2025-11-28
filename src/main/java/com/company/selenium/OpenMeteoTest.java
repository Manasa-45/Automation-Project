package com.company.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenMeteoTest {


    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://open-meteo.com");

            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait2.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Try the API here')]")
            )).click();

            Thread.sleep(2000);
            String url = "https://open-meteo.com/en/docs";

            String actualUrl = driver.getCurrentUrl();
            System.out.println("Actual URL: " + actualUrl);

            if (actualUrl.equals(url)) {
                System.out.println("Correct URL loaded");
            } else {
                System.out.println("Test Failed: Expected  but found+ " + actualUrl);
            }

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
