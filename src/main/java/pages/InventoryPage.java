package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By cartIcon=By.className("shopping_cart_link");
    private By allProducts=By.cssSelector("div[class='inventory_item_description']");
    private By twitterLink=By.cssSelector("a[href='https://twitter.com/saucelabs']");
    private By faceLink=By.cssSelector("a[data-test='social-facebook']");
    private By linikedLink=By.cssSelector("a[data-test='social-linkedin']");
    private By backPackItem=By.id("add-to-cart-sauce-labs-backpack");
    private By boltTShirtItem=By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private By onesieItem=By.id("add-to-cart-sauce-labs-onesie");
    private By removeBackPackItem=By.id("remove-sauce-labs-backpack");
    private By removeonesieItem=By.id("remove-sauce-labs-onesie");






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
    public TwitterPage clickTwitterLink(){
        driver.findElement(twitterLink).click();
        return new TwitterPage(driver);
    }
    public FacebookPage clickFacebookLink(){
        driver.findElement(faceLink).click();
        return new FacebookPage(driver);
    }
    public LinkedInPage clickLinkedLink(){
        driver.findElement(linikedLink).click();
        return new LinkedInPage(driver);
    }
    public CartPage clickCartIcon(){
        driver.findElement(cartIcon).click();
        return new CartPage(driver);
    }
    public void addBackPackItem(){
        driver.findElement(backPackItem).click();
    }
    public void addBoltTshirt(){
        driver.findElement(boltTShirtItem).click();
    }
    public void addonesieItem(){
        driver.findElement(onesieItem).click();
    }
    public Boolean isDisplayedBoltTshirtAddCart(){
        return driver.findElement(boltTShirtItem).isDisplayed();
    }
    public Boolean isDisplayedBackPackRemoveButton(){
        return driver.findElement(removeBackPackItem).isDisplayed();
    }
    public Boolean isDisplayedonesieRemoveButton(){
        return driver.findElement(removeonesieItem).isDisplayed();
    }




}
