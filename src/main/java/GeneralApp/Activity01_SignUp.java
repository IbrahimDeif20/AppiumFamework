package GeneralApp;

import Utilities.Utils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Activity01_SignUp {

    AndroidDriver driver;
    
    public static By errorMessageLocator = By.xpath("//android.widget.Toast[1]");

    public Activity01_SignUp(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioMale")
    private WebElement maleRadioButton;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale")
    private WebElement femaleRadioButton;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    private WebElement countryDropdown;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement letsShopButton;

    @AndroidFindBy(xpath = "//android.widget.Toast[1]")
    private WebElement errorMessageToast;



    public Activity01_SignUp enterName(String name) {
        nameField.sendKeys(name);
        driver.hideKeyboard();
        return this;
    }

    public Activity01_SignUp selectGender(String gender) {
        if(gender.equalsIgnoreCase("male"))
            maleRadioButton.click();
        else
            femaleRadioButton.click();
        return this;
    }

    public Activity01_SignUp selectCountryFromDropdown(String country) {
        countryDropdown.click();
        Utils.scrollToElementUsingAndroidUIAutomator(driver, country);
        Utils.clickOnElement(driver,driver.findElement(By.xpath("//android.widget.TextView" +
                "[@resource-id=\"android:id/text1\" and @text=\"" + country + "\"]")));
        return this;
    }

    public Activity02_HomePage clickLetsShopButton() {
        letsShopButton.click();
        return new Activity02_HomePage(driver);
    }
}
