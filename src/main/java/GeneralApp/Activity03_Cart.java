package GeneralApp;

import Utilities.Utils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Activity03_Cart {

    AndroidDriver driver;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/toolbar_title\"]")
    public static WebElement cartTitle;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    private WebElement jordan6RingsInCart;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    private List<WebElement> productList;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> productPrices;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmountLabel;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement readTermsButton;

    @AndroidFindBy(id = "android:id/button1")
    private WebElement closeTermsButton;

    @AndroidFindBy(className = "android.widget.CheckBox")
    private WebElement checkBox;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedButton;

    public Activity03_Cart(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public boolean verifyJordan6RingsInCart() {
        for (WebElement product : productList) {
            if (product.getText().equalsIgnoreCase("Jordan 6 Rings")) {
                return true;
            }
        }
        return false;
    }

    public String getTotalPrice(){
        return totalAmountLabel.getText();
    }

    public Activity03_Cart readTermsAndConditions(){
        Utils.longPress(driver, readTermsButton, 2000);
        closeTermsButton.click();
        return this;
    }

    public Activity03_Cart checkTheCheckbox(){
        checkBox.click();
        return this;
    }

    public Activity04_WebView clickOnProceedButton(){
        proceedButton.click();
        return new Activity04_WebView(driver);
    }

    public double getProductSum(){
       int count = productList.size();
         double sum = 0;
            for(int i=0; i<count; i++){
                String amountString = productPrices.get(i).getText();
                double amount = Utils.stringToDouble(amountString);
                sum = sum + amount;
            }
        return sum;
    }


}
