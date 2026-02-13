package base;

import pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.DataDriven;

public class BaseTest {
    private WebDriver driver;
    protected LoginPage loginPage;
    protected DataDriven dataDriven;

    @BeforeClass
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }
    @BeforeMethod
    public void goLoginPage(){
        driver.get("https://www.saucedemo.com/");
        loginPage =new LoginPage(driver);

    }

    @AfterClass
    public void tearDown(){
        driver.close();

    }
}
