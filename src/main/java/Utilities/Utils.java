package Utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class Utils {

    public static boolean canScrollMore;

    public static void clickOnElement(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public static void enterText(WebDriver driver, WebElement element, String text) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(element));
        element.sendKeys(text);
    }

    public static String getText(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    public static WebElement byToElement(WebDriver driver, By locator){
        return driver.findElement(locator);
    }

    public static void longPress(WebDriver driver, WebElement element, int duration) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
            "elementId", ((RemoteWebElement) element).getId(),
            "duration", duration
        ));
    }

    public static void swipeAction(WebDriver driver, WebElement element, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", 0.45
        ));
    }

    public static boolean elementDisplayed(WebDriver driver, WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(element));
        return element.isDisplayed();
    }

    public static void scrollToElementUsingAndroidUIAutomator(WebDriver driver, String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"));
    }

    public static void dragAndDrop(WebDriver driver, By sourceLocator, int endX, int endY) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(sourceLocator));
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(sourceLocator)).getId(),
                "endX", endX,
                "endY", endY
        ));
    }

    public static void startActivity(WebDriver driver,String fullPathOfActivity){
        ((JavascriptExecutor)driver).executeScript("mobile: startActivity", ImmutableMap.of(
                "intent",fullPathOfActivity
        ));
    }

    public static String getNameAttributeForPopUps(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.presenceOfElementLocated(locator));
        return driver.findElement(locator).getAttribute("name");
    }

    public static Set<String> getDriverContext(AndroidDriver driver){
        Set<String> handles = driver.getContextHandles();
        for (String handle : handles) {
            System.out.println(handle);
        }
        return handles;
    }

    public static Double stringToDouble(String str){
        return Double.parseDouble(str.replace("$",""));
    }

    public static void scroll(AndroidDriver driver){
        ((JavascriptExecutor)driver).executeScript("window.scrollBy(0,1000)","");
    }
    public static WebDriverWait wait(WebDriver driver){
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public static void scrollToEndAction(WebDriver driver){
        do {
            canScrollMore = (Boolean)((JavascriptExecutor)driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 100, "top", 100, "width", 200, "height", 200,
                    "direction", "down",
                    "percent", 3.0
            ));
        }while (canScrollMore);
    }


}
