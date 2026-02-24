package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private WebDriver driver;
    private By catItemList=By.className("cart_item");
    private By backPackItem=By.cssSelector("a[id='item_4_title_link'] div[class='inventory_item_name']");
    private By boltTshirtItem=By.cssSelector("a[id='item_1_title_link'] div[class='inventory_item_name']");
    private By onesieItem=By.cssSelector("a[id='item_2_title_link'] div[class='inventory_item_name']");
    private By removeBoltTshirtItem=By.id("remove-sauce-labs-bolt-t-shirt");
    private By continueShoppingButton=By.id("continue-shopping");
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
    public String getItemList(){
        List<WebElement> items =driver.findElements(catItemList);
        return String.valueOf(items.size());
    }
    public Boolean backPackItemIsDisplayed(){
        return driver.findElement(backPackItem).isDisplayed();
    }
    public Boolean boltTshirtItemIsDisplayed(){
        return driver.findElement(boltTshirtItem).isDisplayed();
    }
    public Boolean onesieItemIsDisplayed(){
        return driver.findElement(onesieItem).isDisplayed();
    }
    public void removeBoltItem(){
        driver.findElement(removeBoltTshirtItem).click();
    }
    public void clickContinueShoppingButton(){
        driver.findElement(continueShoppingButton).click();
    }


}
