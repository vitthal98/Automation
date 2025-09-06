package TestScript;

import org.testng.Assert;
import org.testng.annotations.Test;
import Genric_Lib.BaseClass;
import POM.login_page;

public class Test_Runner extends BaseClass {

    // Verify login button disabled when fields are empty
    @Test(priority = 1)
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        login_page login = new login_page(driver);

        boolean isEnabled = login.isLoginButtonEnabled();
        System.out.println("Login Button Enabled (empty fields): " + isEnabled);

        Assert.assertFalse(isEnabled, "Login button should be disabled when fields are empty");
    }

    // Verify password field masking and un-masking
    @Test(priority = 2)
    public void testPasswordMaskedToggle() {
        login_page login = new login_page(driver);

        login.enterPassword("Vitthal@123");

        // Before toggle ---> should be masked
        String inputTypeBefore = login.passwordinputfield.getAttribute("type");
        Assert.assertEquals(inputTypeBefore, "password", "Password should be masked initially");

        // Toggle visibility
        login.togglePasswordVisibility();

        // After toggle ---> should be visible
        String inputTypeAfter = login.passwordinputfield.getAttribute("type");
        Assert.assertEquals(inputTypeAfter, "text", "Password should be visible after toggle");
    }

    // Verify invalid login shows error message
    @Test(priority = 3)
    public void testInvalidLoginShowsErrorMsg() {
        login_page login = new login_page(driver);

        login.enterUserID("vitthal123");
        login.enterPassword("Vitthal@123");
        login.clickLogin();

        String error = login.getErrorMessage();
        System.out.println("Error Message: " + error);

        Assert.assertTrue(error.toLowerCase().contains("invalid") || error.toLowerCase().contains("incorrect"),
                "Error message should indicate invalid login");
    }
}
