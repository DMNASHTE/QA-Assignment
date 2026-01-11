package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SovioLoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.sovio.id/");

        // Click Password tab
        driver.findElement(By.xpath("//button[contains(text(),'Password')]")).click();

        // Enter Email
        driver.findElement(By.xpath("//input[@type='email']"))
                .sendKeys("nashtedhanashri0707@gmail.com");

        // Enter Password
        driver.findElement(By.xpath("//input[@type='password']"))
                .sendKeys("Nashtedhanu@1234");

        // Click Sign in
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);

        driver.quit();
    }
}
