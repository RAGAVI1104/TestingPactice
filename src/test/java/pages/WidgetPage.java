package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utilities.ConfigReader;

public class WidgetPage extends BasePage {

    private By dateInput = By.id("datePickerMonthYearInput");
    private By monthDropdown = By.className("react-datepicker__month-select");
    private By yearDropdown = By.className("react-datepicker__year-select");

    private By slider = By.xpath("//input[@type='range']");
    private By sliderValue = By.id("sliderValue");

    private By section1Heading = By.id("section1Heading");
    private By section1Content = By.id("section1Content");

    public WidgetPage(WebDriver driver) {
        super(driver);
    }

    public void openDatePickerPage() {
        driver.get(ConfigReader.getBaseUrl() + "/date-picker");
        removeAds();
    }

    public void selectDate(String month, String year, String day) {
        jsClick(dateInput);

        Select monthSelect = new Select(waitForElement(monthDropdown));
        monthSelect.selectByVisibleText(month);

        Select yearSelect = new Select(waitForElement(yearDropdown));
        yearSelect.selectByVisibleText(year);

        By dayLocator = By.xpath(
                "//div[contains(@class,'react-datepicker__day') " +
                        "and not(contains(@class,'outside-month')) " +
                        "and text()='" + day + "']"
        );

        jsClick(dayLocator);
    }

    public String getSelectedDate() {
        return waitForElement(dateInput).getAttribute("value");
    }

    public void openSliderPage() {
        driver.get(ConfigReader.getBaseUrl() + "/slider");
        removeAds();
    }

    public void moveSlider() {
        WebElement sliderElement = waitForElement(slider);

        actions.clickAndHold(sliderElement)
                .moveByOffset(50, 0)
                .release()
                .perform();
    }

    public int getSliderValue() {
        return Integer.parseInt(waitForElement(sliderValue).getAttribute("value"));
    }

    public void openAccordionPage() {
        driver.get(ConfigReader.getBaseUrl() + "/accordian");
        removeAds();
    }

    public void clickAccordionSection() {
        jsClick(section1Heading);
    }

    public boolean isAccordionContentDisplayed() {
        try {
            return waitForElement(section1Content).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}