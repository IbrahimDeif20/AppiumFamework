package GeneralApp;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Activity02_HomePage {

    AndroidDriver driver;
    int i = 0;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productName")
    private List<WebElement> products;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productAddCart")
    private List<WebElement> buttons;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='ADD TO CART'])[1]")
    private WebElement firstProduct;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='ADD TO CART'])[1]")
    private WebElement secondProduct;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement cartIcon;

    public Activity02_HomePage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public Activity02_HomePage addAirJordan6Rings() {

        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getText();
            if (name.equalsIgnoreCase("Jordan 6 Rings")) {
                buttons.get(i).click();
                System.out.println("Added: " + name);
                break;
            }
        }
        return this;
    }

    public Activity02_HomePage addFirstProductToCart() {
        firstProduct.click();
        return this;
    }

    public Activity02_HomePage addSecondProductToCart() {
        secondProduct.click();
        return this;
    }

    public Activity03_Cart clickOnCartIcon() {
        cartIcon.click();
        return new Activity03_Cart(driver);
    }



}
