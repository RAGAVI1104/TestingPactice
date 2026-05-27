package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @DataProvider(name = "formData")
    public Object[][] formData() {
        return new Object[][]{
                {"Ragavi", "S", "ragavi@test.com", "9876543210", "Maths", "Tamil Nadu"},
                {"Kavi", "R", "kavi@test.com", "9123456780", "English", "Chennai"}
        };
    }

    @Test(dataProvider = "formData")
    public void verifyPracticeFormSubmission(String fName, String lName, String email,
                                             String mobile, String subject, String address) {
        try {
            FormPage form = new FormPage(driver);

            form.openPracticeForm();

            form.fillForm(
                    fName,
                    lName,
                    email,
                    mobile,
                    subject,
                    address
            );

            Assert.assertTrue(
                    form.isSubmissionSuccessful(),
                    "Form submission failed"
            );

            form.closePopupIfVisible();

        } catch (Exception e) {
            Assert.fail("Form submission test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyRadioButtonSelection() {
        try {
            FormPage form = new FormPage(driver);

            form.openPracticeForm();

            form.fillForm(
                    "Ragavi",
                    "S",
                    "ragavi@test.com",
                    "9876543210",
                    "Maths",
                    "Karur"
            );

            Assert.assertTrue(
                    form.isMaleSelected(),
                    "Male radio button was not selected"
            );

            form.closePopupIfVisible();

        } catch (Exception e) {
            Assert.fail("Radio button test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyEmptyMandatoryFieldsError() {
        try {
            FormPage form = new FormPage(driver);

            form.openPracticeForm();

            form.submitEmptyForm();

            Assert.assertTrue(
                    form.isMandatoryFieldErrorShown(),
                    "Mandatory field error not shown"
            );

        } catch (Exception e) {
            Assert.fail("Empty form validation test failed due to: " + e.getMessage());
        }
    }
}