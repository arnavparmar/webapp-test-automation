package tests;
import com.driverManager.DriverManager;
import com.setup.LoginPage;
import com.utilities.Utils;
import org.testng.annotations.Test;

public class LoginTest extends TestSetup {

    LoginPage loginPage;
    Utils utils;


    @Test
    public void testLogin() throws Exception {
        utils = new Utils();
        loginPage = new LoginPage(DriverManager.getDriver());

        // Use reusable login function
        utils.webLogin();

        // Now call the method from LoginPage class properly
        loginPage.logout();
    }
}
