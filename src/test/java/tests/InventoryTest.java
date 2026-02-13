package tests;

import base.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class InventoryTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(InventoryTest.class);

    @Test
    public void testInventoryPage(){
        SoftAssert softAssert = new SoftAssert();
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage=loginPage.clickLoginButton();
        softAssert.assertEquals(inventoryPage.getTitle(),"Swag Labs","Wrong Title");
        softAssert.assertEquals(inventoryPage.getNumberOfProducts(),"6","The number of products isn't correct");
        softAssert.assertTrue(inventoryPage.cartIsDisplayed(),"The icon isn't displayed");
        softAssert.assertAll();

    }

}
