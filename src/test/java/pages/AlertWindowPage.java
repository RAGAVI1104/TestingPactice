package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;

public class AlertWindowPage extends BasePage {

    private By alertsFrameCard = By.xpath("//h5[text()='Alerts, Frame & Windows']");
    private By alertsMenu = By.xpath("//span[text()='Alerts']");
    private By browserWindowsMenu = By.xpath("//span[text()='Browser Windows']");

    private By simpleAlertButton = By.id("alertButton");
    private By confirmAlertButton = By.id("confirmButton");
    private By promptAlertButton = By.id("promtButton");

    private By confirmResult = By.id("confirmResult");
    private By promptResult = By.id("promptResult");

    private By newTabButton = By.id("tabButton");
    private By sampleHeading = By.id("sampleHeading");

    public AlertWindowPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertsPage() {
        click(alertsFrameCard);
        click(alertsMenu);
    }

    public void acceptSimpleAlert() {
        click(simpleAlertButton);
        switchToAlert().accept();
    }

    public void dismissConfirmAlert() {
        click(confirmAlertButton);
        switchToAlert().dismiss();
    }

    public String getConfirmResult() {
        return getText(confirmResult);
    }

    public void enterPromptAlert(String text) {
        click(promptAlertButton);
        Alert alert = switchToAlert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String getPromptResult() {
        return getText(promptResult);
    }

    public void openBrowserWindowPage() {
        click(alertsFrameCard);
        click(browserWindowsMenu);
    }

    public void openNewTabAndSwitch() {
        click(newTabButton);
        switchToNewWindow();
    }

    public boolean isNewTabOpened() {
        return isDisplayed(sampleHeading);
    }
}