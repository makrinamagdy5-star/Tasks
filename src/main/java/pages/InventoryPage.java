package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By cartIcon=By.className("shopping_cart_link");
    private By allProducts=By.cssSelector("div[class='inventory_item_description']");


    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }
    public String getUrl(){
        return driver.getCurrentUrl();

    }
    public String getTitle(){
        return driver.getTitle();
    }
    public Boolean cartIsDisplayed(){
        return driver.findElement(cartIcon).isDisplayed();
    }
    public String getNumberOfProducts(){
        List<WebElement> products=driver.findElements(allProducts);
        return String.valueOf(products.size());

    }


}
