package base;

import org.testng.annotations.AfterMethod;
import pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.DataDriven;
import utils.WindowManager;

public class BaseTest {
    private WebDriver driver;
    protected LoginPage loginPage;
    protected DataDriven dataDriven;
    protected WindowManager windowManager;

    @BeforeClass
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }
    @BeforeMethod
    public void goLoginPage(){
        driver.get("https://www.saucedemo.com/");
        loginPage =new LoginPage(driver);
        windowManager=new WindowManager(driver);

    }

    @AfterClass
    public void tearDown(){
        driver.quit();

    }
}
