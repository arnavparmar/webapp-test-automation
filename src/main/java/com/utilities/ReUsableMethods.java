package com.utilities;

import com.setup.BaseClass;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

public class ReUsableMethods extends BaseClass {
    public static void webEnterText(WebElement ielement, String str) {
        ielement.sendKeys(str);
    }
    public static void webEnterPassword(WebElement ielement, String str) {
        ielement.sendKeys(str);
    }

    public static void webClickElement(WebElement object, String elementname) {

       // WebWait.fluentWaitForClickable(object);
        int i = 0;
        while (i < 3) {
            try {
                object.click();
                break;
            } catch (StaleElementReferenceException ex) {

            }
            i++;
        }

    }
}
