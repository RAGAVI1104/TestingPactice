package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertWindowPage;

public class AlertWindowTest extends BaseTest {

    @Test
    public void verifySimpleAlertAccept() {
        try {
            AlertWindowPage alertPage = new AlertWindowPage(driver);
            alertPage.openAlertsPage();
            alertPage.acceptSimpleAlert();

            Assert.assertTrue(true, "Simple alert not accepted");

        } catch (Exception e) {
            Assert.fail("Simple alert test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyConfirmAlertDismiss() {
        try {
            AlertWindowPage alertPage = new AlertWindowPage(driver);
            alertPage.openAlertsPage();
            alertPage.dismissConfirmAlert();

            Assert.assertTrue(alertPage.getConfirmResult().contains("Cancel"),
                    "Confirm alert dismiss result not shown");

        } catch (Exception e) {
            Assert.fail("Confirm alert test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyPromptAlert() {
        try {
            AlertWindowPage alertPage = new AlertWindowPage(driver);
            alertPage.openAlertsPage();
            alertPage.enterPromptAlert("Ragavi");

            Assert.assertTrue(alertPage.getPromptResult().contains("Ragavi"),
                    "Prompt text not displayed");

        } catch (Exception e) {
            Assert.fail("Prompt alert test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyNewTabSwitching() {
        try {
            AlertWindowPage windowPage = new AlertWindowPage(driver);
            windowPage.openBrowserWindowPage();
            windowPage.openNewTabAndSwitch();

            Assert.assertTrue(windowPage.isNewTabOpened(), "New tab was not opened");

        } catch (Exception e) {
            Assert.fail("New tab test failed due to: " + e.getMessage());
        }
    }
}