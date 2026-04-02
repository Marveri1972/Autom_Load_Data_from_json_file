package souceDemo;

import POC.LoginPage;
import POC.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import souceDemoPOM.Base;
import souceDemoPOM.GlobalVariables;

public class LoginPOM {
    WebDriver driver;
    Base base;
    LoginPage loginPage;
    ProductsPage productsPage;
    String validUser;
    String validPassword;
    String invalidPassword;

    @BeforeTest
    public void beforeTest(){
        base = new Base(driver);
        driver = base.setupChromedriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

        // Get test data
        validUser = base.getJSONValue("LoginData","validUser","username");
        validPassword = base.getJSONValue("LoginData","validUser","password");
        invalidPassword = base.getJSONValue("LoginData","invalidUser","password");

    }
    @AfterTest
    public void afterTest(){

        base.close();
    }

    @Test
    public void test001(){
        /*
        1- Enter valid username
        2- Enter valid password
        3- click login button
        4- Validate user is logged
        */
        // Launch browser
        base.lounchBrowser(GlobalVariables.SOUCE_URL);

        loginPage.loginSauce(validUser, validPassword);

        Assert.assertTrue(productsPage.isUserLogged(),"Validate user is logged");

    }
    @Test
    public void test002(){
        /*
        1- Enter valid username
        2- Enter invalid password
        3- click login button
        4- Validate error message
        */
        // Launch browser
        base.lounchBrowser(GlobalVariables.SOUCE_URL);

        String expectedResult = "Email and Password Doesn't match";

        loginPage.loginSauce(validUser, invalidPassword);

        Assert.assertTrue(loginPage.validateInvalidUserErrorMessage(expectedResult),"Validate Invalid User error");

    }
}
