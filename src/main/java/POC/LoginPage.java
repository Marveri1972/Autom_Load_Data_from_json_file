package POC;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import souceDemoPOM.Base;

public class LoginPage extends Base {
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    //POC Page Object Class, tiene objectos,
    // metodos customizados

    By txtUserName = By.xpath("//input[@name='email1']");
    By txtPassword = By.xpath("//input[@name='password1']");
    By btnLogin = By.xpath("//button[@type='submit']");
    By lblErrorMessageInvalidUser = By.xpath("//h2[@class='errorMessage']");

    public void loginSauce(String username, String password){
        type(username, txtUserName);
        type(password, txtPassword);
        click(btnLogin);
        implicitWait();

    }

    public boolean validateInvalidUserErrorMessage(String expectedErrorMessage){
        if (expectedErrorMessage.equalsIgnoreCase(getText(lblErrorMessageInvalidUser))){
        return true;
    }
        return false;
  }
}