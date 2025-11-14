package GeneralApp;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Activity04_WebView {

    AndroidDriver driver;

    public static By googleSearchBoxLocator = By.name("q");

    @AndroidFindBy(className = "android.webkit.WebView")
    public WebElement webView;

    public Activity04_WebView(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public boolean isWebViewDisplayed(){
        return webView.isDisplayed();
    }

    public Activity04_WebView pressEnterKey(By locator){
        driver.findElement(locator).sendKeys(Keys.ENTER);
        return this;
    }

    public void pressBackButton(){
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

}
