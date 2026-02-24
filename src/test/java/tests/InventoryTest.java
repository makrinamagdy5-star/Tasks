package tests;

import base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;

public class InventoryTest extends BaseTest {
    SoftAssert softAssert = new SoftAssert();

    @Test
    public void testInventoryPage(){
       // SoftAssert softAssert = new SoftAssert();
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage=loginPage.clickLoginButton();
        softAssert.assertEquals(inventoryPage.getTitle(),"Swag Labs","Wrong Title");
        softAssert.assertEquals(inventoryPage.getNumberOfProducts(),"6","The number of products isn't correct");
        softAssert.assertTrue(inventoryPage.cartIsDisplayed(),"The icon isn't displayed");
        softAssert.assertAll();

    }

    @Test
    public void testClickTwitterLink(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        //go twitter page
        var twitterPage=loginPage.clickLoginButton().clickTwitterLink();
        windowManager.switchToTab("X");
        Assert.assertTrue(twitterPage.getUrl().contains("x.com"));
    }
    @Test
    public void testClickFaceLink(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        //go facebook page
        var facebookPage=loginPage.clickLoginButton().clickFacebookLink();
        windowManager.switchToTab("Sauce Labs");
        Assert.assertTrue(facebookPage.getUrl().contains("facebook"));
    }
    @Test
    public void testClickLinkedLink(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        //go linkedin page
        var linkedInPage=loginPage.clickLoginButton().clickLinkedLink();
        windowManager.switchToTab("LinkedIn");
        Assert.assertTrue(linkedInPage.getUrl().contains("linkedin"));
    }





}
