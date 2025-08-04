package com.utilities;

import com.driverManager.DriverManager;
import com.setup.BaseClass;
import com.setup.LoginPage;

public class Utils extends BaseClass {

    public void webLogin() throws Exception {
        DriverManager.getDriver().get(getURL);
        LoginPage lp = new LoginPage(DriverManager.getDriver());

        ReUsableMethods.webEnterText(lp.txtUsername, username);
        ReUsableMethods.webEnterPassword(lp.txtPassword, password);
        ReUsableMethods.webClickElement(lp.btnLogin, "Login Button");
    }
}
