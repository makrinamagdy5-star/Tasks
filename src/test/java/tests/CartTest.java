package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.assertEquals;

public class CartTest extends BaseTest {
    SoftAssert softAssert = new SoftAssert();

    @Test (priority = 1)
    public void testListItems(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var cartPage=loginPage.clickLoginButton().clickCartIcon();
        assertEquals(cartPage.getItemList(),"0","The cart isn't empty");
    }

    @Test(priority = 2)
    public void addItemsAndRemove(){
        loginPage.setUserName("standard_user");
        loginPage.setPassword("secret_sauce");
        var inventoryPage=loginPage.clickLoginButton();
        //add items to cart
        inventoryPage.addBackPackItem();
        inventoryPage.addBoltTshirt();
        inventoryPage.addonesieItem();
        //go cart page
        var cartPage=inventoryPage.clickCartIcon();
        softAssert.assertEquals(cartPage.getItemList(),"3","The cart doesn't contain 3 items");
        softAssert.assertTrue(cartPage.backPackItemIsDisplayed(),"The item backPack isn't displayed");
        softAssert.assertTrue(cartPage.boltTshirtItemIsDisplayed(),"The item boltTshirt isn't displayed");
        softAssert.assertTrue(cartPage.onesieItemIsDisplayed(),"The item onesie isn't displayed");

        cartPage.removeBoltItem();
        //go inventory page
        cartPage.clickContinueShoppingButton();
        softAssert.assertTrue(inventoryPage.isDisplayedBoltTshirtAddCart(),"Add cart isn't displayed");
        softAssert.assertTrue(inventoryPage.isDisplayedBackPackRemoveButton(),"remove button isn't displayed");
        softAssert.assertTrue(inventoryPage.isDisplayedonesieRemoveButton(),"remove button isn't displayed");
        softAssert.assertAll();



    }
}
