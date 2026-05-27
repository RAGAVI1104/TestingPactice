package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends BaseTest {

    @Test
    public void verifyDatePicker() {
        try {
            WidgetPage widget = new WidgetPage(driver);

            widget.openDatePickerPage();

            widget.selectDate("May", "2026", "27");

            String actualDate = widget.getSelectedDate();

            System.out.println("Selected Date: " + actualDate);

            Assert.assertFalse(
                    actualDate.isEmpty(),
                    "Date was not selected"
            );

        } catch (Exception e) {
            Assert.fail("Date picker test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifySliderMovement() {
        try {
            WidgetPage widget = new WidgetPage(driver);

            widget.openSliderPage();

            int before = widget.getSliderValue();

            widget.moveSlider();

            int after = widget.getSliderValue();

            System.out.println("Before Slider Value: " + before);
            System.out.println("After Slider Value: " + after);

            Assert.assertNotEquals(
                    after,
                    before,
                    "Slider value did not change"
            );

        } catch (Exception e) {
            Assert.fail("Slider test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyAccordion() {
        try {
            WidgetPage widget = new WidgetPage(driver);

            widget.openAccordionPage();

            widget.clickAccordionSection();

            Assert.assertTrue(
                    widget.isAccordionContentDisplayed(),
                    "Accordion content not displayed"
            );

        } catch (Exception e) {
            Assert.fail("Accordion test failed due to: " + e.getMessage());
        }
    }
}