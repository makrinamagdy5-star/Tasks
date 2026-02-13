package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.DataDriven;

import java.io.IOException;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() throws IOException{
        String username = DataDriven.getUsername("valid_login");
        String password = DataDriven.getPassword("valid_login");
        loginPage.setUserName(username);
        loginPage.setPassword(password);
        var inventoryPage=loginPage.clickLoginButton();
        assertTrue(inventoryPage.getUrl().contains("/inventory.html"),
                "User is NOT redirected to Inventory page");


    }
    @Test
    public void testInvalidLogin()throws IOException{
        String username = DataDriven.getUsername("invalid_login");
        String password = DataDriven.getPassword("invalid_login");
        loginPage.setUserName(username);
        loginPage.setPassword(password);
        loginPage.clickLoginButton();
        assertTrue(loginPage.getErrorText().contains("Username and password do not match"),
                "wrong Message");
    }
    @Test
    public void testLoginWithoutPassword()throws IOException{
        String username = DataDriven.getUsername("without_password");
        String password = DataDriven.getPassword("without_password");
        loginPage.setUserName(username);
        loginPage.setPassword(password);
        loginPage.clickLoginButton();
        assertTrue(loginPage.getErrorText().contains("Password is required"),
                "wrong Message");
    }



}
