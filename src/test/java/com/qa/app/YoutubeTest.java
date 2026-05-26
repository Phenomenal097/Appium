package com.qa.app;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.net.URL;
import java.time.Duration;

public class YoutubeTest {
    AndroidDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("OPPO Reno10 Pro");
        options.setUdid("3e6ed509");
        options.setPlatformVersion("15");
        options.setAppPackage("com.google.android.youtube");
        options.setAppActivity("com.google.android.youtube.app.honeycomb.Shell$HomeActivity");
        options.setNoReset(true);
        options.setCapability("appium:forceAppLaunch", true);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("Application started!!");
    }

    @Test
    public void searchTest() throws InterruptedException {
        WebElement search = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Search']"));
        search.click();
        WebElement searchBar = driver.findElement(By.id("com.google.android.youtube:id/search_edit_text"));
        searchBar.sendKeys("Spen LC");
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        WebElement channelLogo = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc='Go to channel']")));
        channelLogo = driver.findElement(By.xpath("//android.widget.ImageView[@content-desc='Go to channel']"));
        Assert.assertTrue(channelLogo.isDisplayed());
    }
}