package POC;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import souceDemoPOM.Base;

public class ProductsPage extends Base {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    //Elementos
    By frmProductsHeader = By.xpath("//div[@class='navbar-menu-logo']");
    public boolean isUserLogged(){
        return isElementDisplayed(frmProductsHeader);
    }
}
