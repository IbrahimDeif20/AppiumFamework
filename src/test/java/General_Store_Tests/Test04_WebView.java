package General_Store_Tests;

import GeneralApp.Activity01_SignUp;
import GeneralApp.Activity02_HomePage;
import GeneralApp.Activity04_WebView;
import Utilities.Utils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class Test04_WebView {

    AndroidDriver driver;
    AppiumDriverLocalService service;

    @BeforeMethod
    public void setup() throws MalformedURLException, URISyntaxException {
        service = new AppiumServiceBuilder().
                withAppiumJS(new File("C:\\Users\\ibrahem\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723)
                .build();
        service.start();
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Escanor");
        options.setChromedriverExecutable("C:\\Users\\ibrahem\\Downloads\\chromedriver-win64\\chromedriver.exe");
        options.setApp("D:\\Mobile Testing\\AppiumFile\\General-Store.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        new Activity01_SignUp(driver)
                .enterName("Ibrahim");
        driver.hideKeyboard();
        new Activity01_SignUp(driver)
                .selectGender("male")
                .selectCountryFromDropdown("Argentina")
                .clickLetsShopButton();
    }

    @Test
    public void verifyGoingBackToNativeAppFromWebViewTC(){
        new Activity02_HomePage(driver)
                .addFirstProductToCart()
                .addSecondProductToCart()
                .clickOnCartIcon()
                .readTermsAndConditions()
                .checkTheCheckbox()
                .clickOnProceedButton()
                .isWebViewDisplayed();
        driver.context("WEBVIEW_com.androidsample.generalstore");
        Utils.enterText(driver, driver.findElement(Activity04_WebView.googleSearchBoxLocator), "Tennis");
        new Activity04_WebView(driver).pressEnterKey(Activity04_WebView.googleSearchBoxLocator)
                        .pressBackButton();
        driver.context("NATIVE_APP");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
        service.stop();
    }
}
