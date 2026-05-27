package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;

public class FramePage extends BasePage {

    private By frame1 = By.id("frame1");
    private By frameHeading = By.id("sampleHeading");
    private By mainHeading = By.xpath("//div[contains(@class,'main-header')]");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public void openFramesPage() {
        driver.get(ConfigReader.getBaseUrl() + "/frames");
        removeAds();
    }

    public String getTextInsideFrame() {
        driver.switchTo().frame(waitForElement(frame1));

        String text = waitForElement(frameHeading).getText();

        driver.switchTo().defaultContent();

        return text;
    }

    public boolean isMainPageAccessible() {
        try {
            driver.switchTo().defaultContent();
            return waitForElement(mainHeading).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void openNestedFramesPage() {
        driver.get(ConfigReader.getBaseUrl() + "/nestedframes");
        removeAds();
    }

    public boolean verifyNestedFrameText() {
        try {
            driver.switchTo().frame("frame1");

            boolean parentText =
                    driver.getPageSource().contains("Parent frame");

            driver.switchTo().frame(0);

            boolean childText =
                    driver.getPageSource().contains("Child Iframe");

            driver.switchTo().defaultContent();

            return parentText && childText;

        } catch (Exception e) {
            driver.switchTo().defaultContent();
            return false;
        }
    }

    public void openFramePage() {
        openFramesPage();
    }

    public void switchToFrame() {
        driver.switchTo().frame(waitForElement(frame1));
    }

    public String getFrameText() {
        return waitForElement(frameHeading).getText();
    }

    public void switchBackToMainPage() {
        driver.switchTo().defaultContent();
    }
}