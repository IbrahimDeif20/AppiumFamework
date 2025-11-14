package General_Store_Tests;

import GeneralApp.Activity01_SignUp;
import Utilities.Utils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class Test01_Signup {

    AndroidDriver driver;
    AppiumDriverLocalService service;

    @BeforeMethod
    public void setup() throws MalformedURLException, URISyntaxException {
        service = new AppiumServiceBuilder().
                withAppiumJS(new File("C:\\Users\\ibrahem\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
        service.start();
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Escanor");
        options.setApp("D:\\Mobile Testing\\AppiumFile\\General-Store.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void fillForm() {
        new Activity01_SignUp(driver)
                .enterName("Ibrahim")
                .selectGender("male")
                .selectCountryFromDropdown("Argentina")
                .clickLetsShopButton();
    }

    @Test
    public void verifyErrorMessage() {
        new Activity01_SignUp(driver)
                .selectGender("male")
                .selectCountryFromDropdown("Argentina")
                .clickLetsShopButton();
        String errorMessage = Utils.getNameAttributeForPopUps(driver, Activity01_SignUp.errorMessageLocator);
        Assert.assertEquals(errorMessage, "Please enter your name");
    }


    @AfterMethod
    public void tearDown() {
        driver.quit();
        service.stop();
    }
}
