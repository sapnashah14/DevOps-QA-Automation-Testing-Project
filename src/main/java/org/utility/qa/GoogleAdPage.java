
package org.utility.qa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleAdPage {

    private WebDriver driver;

    private By adFrame = By.cssSelector(
        "iframe[id^='aswift_'][src*='zrt_lookup_fy2021.html']"
    );

    private By closeButton = By.id("dismiss-button");

    public GoogleAdPage(WebDriver driver) {
        this.driver = driver;
    }

    public void handleAd() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(5)
        );

        try {
            driver.switchTo().defaultContent();

            System.out.println("Checking for Google advertisement...");

            wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(adFrame)
            );

            System.out.println("Advertisement iframe found.");

            wait.until(
                ExpectedConditions.elementToBeClickable(closeButton)
            ).click();

            System.out.println("Google advertisement closed.");

        } catch (TimeoutException e) {

            System.out.println(
                "No visible advertisement found. Continuing test."
            );

        } finally {

            driver.switchTo().defaultContent();
        }
    }
}
